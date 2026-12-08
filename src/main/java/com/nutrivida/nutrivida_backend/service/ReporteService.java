package com.nutrivida.nutrivida_backend.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nutrivida.nutrivida_backend.dto.ReporteAtencionesResponse;
import com.nutrivida.nutrivida_backend.dto.ReporteCriticosResponse;
import com.nutrivida.nutrivida_backend.exception.ApiException;
import com.nutrivida.nutrivida_backend.model.Cita;
import com.nutrivida.nutrivida_backend.model.Nutricionista;
import com.nutrivida.nutrivida_backend.repository.CitaRepository;
import com.nutrivida.nutrivida_backend.repository.NutricionistaRepository;
import com.nutrivida.nutrivida_backend.util.Jornada;

// Reportes del panel administrativo. Solo devuelve conteos y datos de los profesionales:
// nunca nombres, RUT, correos ni datos clínicos de los pacientes.
@Service
@Transactional(readOnly = true)
public class ReporteService {

    // Período por defecto del reporte de atenciones: 30 días hacia atrás y 30 hacia adelante
    static final int DIAS_POR_DEFECTO = 30;
    static final int MAX_DIAS_PERIODO = 366;

    // Ítems críticos: se mira la disponibilidad de los próximos N días
    static final int DIAS_CRITICOS_POR_DEFECTO = 14;
    static final int MAX_DIAS_CRITICOS = 60;
    // Un profesional es crítico si le quedan 10 bloques libres o menos, o si su ocupación llega al 80 %
    static final int UMBRAL_BLOQUES_LIBRES = 10;
    static final int UMBRAL_OCUPACION = 80;

    private static final List<String> ESTADOS = List.of(Cita.PENDIENTE, Cita.CONFIRMADA, Cita.REPROGRAMADA,
            Cita.ATENDIDA, Cita.NO_ASISTIO, Cita.CANCELADA, Cita.RECHAZADA);

    private final CitaRepository citas;
    private final NutricionistaRepository nutricionistas;

    public ReporteService(CitaRepository citas, NutricionistaRepository nutricionistas) {
        this.citas = citas;
        this.nutricionistas = nutricionistas;
    }

    // ---------- Reporte de atenciones ----------

    public ReporteAtencionesResponse atenciones(String desdeTexto, String hastaTexto) {
        LocalDate hoy = LocalDate.now();
        LocalDate desde = desdeTexto == null || desdeTexto.isBlank() ? hoy.minusDays(DIAS_POR_DEFECTO) : leerFecha(desdeTexto, "desde");
        LocalDate hasta = hastaTexto == null || hastaTexto.isBlank() ? hoy.plusDays(DIAS_POR_DEFECTO) : leerFecha(hastaTexto, "hasta");
        if (hasta.isBefore(desde)) {
            throw ApiException.solicitudInvalida("La fecha \"hasta\" debe ser igual o posterior a \"desde\".");
        }
        if (ChronoUnit.DAYS.between(desde, hasta) > MAX_DIAS_PERIODO) {
            throw ApiException.solicitudInvalida("El período no puede superar " + MAX_DIAS_PERIODO + " días.");
        }

        List<Cita> lista = citas.findByFechaBetweenOrderByFechaAscHoraAsc(desde, hasta);

        Map<String, Long> porEstado = new LinkedHashMap<>();
        ESTADOS.forEach(e -> porEstado.put(e, 0L));
        lista.forEach(c -> porEstado.merge(c.getEstado(), 1L, Long::sum));

        Map<String, long[]> meses = new TreeMap<>();
        Map<Integer, long[]> porNut = new LinkedHashMap<>();
        Map<Integer, Nutricionista> nuts = new LinkedHashMap<>();
        for (Cita c : lista) {
            sumar(meses.computeIfAbsent(c.getFecha().toString().substring(0, 7), k -> new long[3]), c);
            Nutricionista n = c.getNutricionista();
            nuts.putIfAbsent(n.getId(), n);
            sumar(porNut.computeIfAbsent(n.getId(), k -> new long[3]), c);
        }

        List<ReporteAtencionesResponse.Periodo> porMes = new ArrayList<>();
        meses.forEach((mes, v) -> porMes.add(new ReporteAtencionesResponse.Periodo(mes, v[0], v[1], v[2])));

        List<ReporteAtencionesResponse.PorNutricionista> distribucion = new ArrayList<>();
        porNut.forEach((id, v) -> {
            Nutricionista n = nuts.get(id);
            distribucion.add(new ReporteAtencionesResponse.PorNutricionista(n.getCodigo(), n.getNombre(), v[0], v[1], v[2],
                    tasaInasistencia(v[1], v[2])));
        });
        distribucion.sort(Comparator.comparingLong(ReporteAtencionesResponse.PorNutricionista::solicitudes).reversed());

        long atendidas = porEstado.getOrDefault(Cita.ATENDIDA, 0L);
        long noAsistio = porEstado.getOrDefault(Cita.NO_ASISTIO, 0L);
        return new ReporteAtencionesResponse(desde, hasta, lista.size(), porEstado, atendidas, noAsistio,
                tasaInasistencia(atendidas, noAsistio), porMes, distribucion);
    }

    // v = [solicitudes, atendidas, noAsistio]
    private static void sumar(long[] v, Cita c) {
        v[0]++;
        if (Cita.ATENDIDA.equals(c.getEstado())) v[1]++;
        if (Cita.NO_ASISTIO.equals(c.getEstado())) v[2]++;
    }

    // No asistió / (Atendida + No asistió), en porcentaje con un decimal. Sin asistencias registradas: null.
    static Double tasaInasistencia(long atendidas, long noAsistio) {
        long total = atendidas + noAsistio;
        if (total == 0) return null;
        return Math.round(noAsistio * 1000.0 / total) / 10.0;
    }

    // ---------- Ítems críticos ----------

    public ReporteCriticosResponse criticos(Integer dias) {
        int n = dias == null ? DIAS_CRITICOS_POR_DEFECTO : dias;
        if (n < 1 || n > MAX_DIAS_CRITICOS) {
            throw ApiException.solicitudInvalida("\"dias\" debe estar entre 1 y " + MAX_DIAS_CRITICOS + ".");
        }
        LocalDateTime ahora = LocalDateTime.now();
        LocalDate desde = ahora.toLocalDate();
        LocalDate hasta = desde.plusDays(n - 1L);

        List<Cita> delPeriodo = citas.findByFechaBetweenOrderByFechaAscHoraAsc(desde, hasta);
        List<ReporteCriticosResponse.Item> items = new ArrayList<>();
        for (Nutricionista nut : nutricionistas.findAll()) {
            Jornada jornada = Jornada.de(nut.getDias(), nut.getHorario());
            Set<LocalDateTime> bloques = new HashSet<>(jornada.bloques(desde, hasta, ahora));
            int ocupados = (int) delPeriodo.stream()
                    .filter(c -> c.getNutricionista().getId().equals(nut.getId()))
                    .filter(Cita::estaActiva)
                    .filter(c -> bloques.contains(c.inicio()))
                    .count();
            items.add(item(nut.getCodigo(), nut.getNombre(), nut.getDias(), nut.getHorario(), jornada.horas(),
                    bloques.size(), ocupados));
        }
        items.sort(Comparator.comparing(ReporteCriticosResponse.Item::critico).reversed()
                .thenComparingInt(ReporteCriticosResponse.Item::bloquesDisponibles));
        return new ReporteCriticosResponse(desde, hasta, UMBRAL_BLOQUES_LIBRES, UMBRAL_OCUPACION, items);
    }

    static ReporteCriticosResponse.Item item(String codigo, String nombre, String dias, String horario, double horas,
            int ofertados, int ocupados) {
        int disponibles = Math.max(ofertados - ocupados, 0);
        double ocupacion = ofertados == 0 ? 0 : Math.round(ocupados * 1000.0 / ofertados) / 10.0;
        String motivo;
        if (ofertados == 0) {
            motivo = "Sin horario de atención en el período";
        } else if (disponibles <= UMBRAL_BLOQUES_LIBRES) {
            motivo = "Quedan " + disponibles + " bloques libres";
        } else if (ocupacion >= UMBRAL_OCUPACION) {
            motivo = "Ocupación de " + ocupacion + " %";
        } else {
            motivo = null;
        }
        return new ReporteCriticosResponse.Item(codigo, nombre, dias, horario, horas,
                ofertados, ocupados, disponibles, ocupacion, motivo != null, motivo);
    }

    private static LocalDate leerFecha(String texto, String campo) {
        try {
            return LocalDate.parse(texto.trim());
        } catch (DateTimeParseException e) {
            throw ApiException.solicitudInvalida("La fecha \"" + campo + "\" no es válida: usa el formato AAAA-MM-DD.");
        }
    }
}
