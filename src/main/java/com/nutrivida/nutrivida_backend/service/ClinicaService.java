package com.nutrivida.nutrivida_backend.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nutrivida.nutrivida_backend.dto.FichaRequest;
import com.nutrivida.nutrivida_backend.dto.FichaResponse;
import com.nutrivida.nutrivida_backend.dto.MedicionRequest;
import com.nutrivida.nutrivida_backend.dto.MedicionResponse;
import com.nutrivida.nutrivida_backend.dto.PlanRequest;
import com.nutrivida.nutrivida_backend.dto.PlanResponse;
import com.nutrivida.nutrivida_backend.exception.ApiException;
import com.nutrivida.nutrivida_backend.model.FichaClinica;
import com.nutrivida.nutrivida_backend.model.Medicion;
import com.nutrivida.nutrivida_backend.model.PlanAlimenticio;
import com.nutrivida.nutrivida_backend.model.Usuario;
import com.nutrivida.nutrivida_backend.repository.FichaClinicaRepository;
import com.nutrivida.nutrivida_backend.repository.MedicionRepository;
import com.nutrivida.nutrivida_backend.repository.PlanAlimenticioRepository;
import com.nutrivida.nutrivida_backend.repository.UsuarioRepository;

// Datos clínicos del paciente: ficha, mediciones y plan alimenticio.
// Reglas de acceso:
// - Ver: el propio paciente o el nutricionista que lo atiende (tiene o tuvo una cita con él).
// - Guardar o registrar: solo el nutricionista que lo atiende.
// - Cualquier otra cuenta (otro nutricionista, otro paciente o el ADMIN): 403. Son datos de salud.
@Service
public class ClinicaService {

    private static final BigDecimal CIEN = BigDecimal.valueOf(100);

    private final FichaClinicaRepository fichas;
    private final MedicionRepository mediciones;
    private final PlanAlimenticioRepository planes;
    private final UsuarioRepository usuarios;
    private final CitaService citaService;

    public ClinicaService(FichaClinicaRepository fichas, MedicionRepository mediciones,
            PlanAlimenticioRepository planes, UsuarioRepository usuarios, CitaService citaService) {
        this.fichas = fichas;
        this.mediciones = mediciones;
        this.planes = planes;
        this.usuarios = usuarios;
        this.citaService = citaService;
    }

    // ---------- Ficha clínica ----------

    @Transactional(readOnly = true)
    public FichaResponse verFicha(Integer pacienteId, Usuario actual) {
        Usuario paciente = exigirLectura(pacienteId, actual);
        return fichas.findByPacienteId(pacienteId)
                .map(FichaResponse::de)
                .orElseGet(() -> FichaResponse.vacia(paciente));
    }

    // Crea la ficha la primera vez y la actualiza las siguientes
    @Transactional
    public FichaResponse guardarFicha(Integer pacienteId, FichaRequest datos, Usuario actual) {
        Usuario paciente = exigirEscritura(pacienteId, actual);
        FichaClinica ficha = fichas.findByPacienteId(pacienteId).orElseGet(() -> {
            FichaClinica nueva = new FichaClinica();
            nueva.setPaciente(paciente);
            return nueva;
        });
        ficha.setAntecedentes(limpiar(datos.antecedentes()));
        ficha.setObjetivo(limpiar(datos.objetivo()));
        ficha.setActualizadoPor(actual);
        return FichaResponse.de(fichas.save(ficha));
    }

    // ---------- Mediciones ----------

    // Historial de la más antigua a la más reciente, cada una con la variación respecto de la anterior
    @Transactional(readOnly = true)
    public List<MedicionResponse> listarMediciones(Integer pacienteId, Usuario actual) {
        exigirLectura(pacienteId, actual);
        List<Medicion> lista = mediciones.findByPacienteIdOrderByFechaAscIdAsc(pacienteId);
        List<MedicionResponse> respuesta = new ArrayList<>();
        Medicion anterior = null;
        for (Medicion m : lista) {
            respuesta.add(MedicionResponse.de(m, anterior));
            anterior = m;
        }
        return respuesta;
    }

    @Transactional
    public MedicionResponse registrarMedicion(Integer pacienteId, MedicionRequest datos, Usuario actual) {
        Usuario paciente = exigirEscritura(pacienteId, actual);
        Medicion m = new Medicion();
        m.setPaciente(paciente);
        m.setRegistradoPor(actual);
        m.setFecha(leerFechaNoFutura(datos.fecha()));
        m.setPeso(datos.peso().setScale(1, RoundingMode.HALF_UP));
        m.setTalla(datos.talla().setScale(1, RoundingMode.HALF_UP));
        m.setCintura(datos.cintura() == null ? null : datos.cintura().setScale(1, RoundingMode.HALF_UP));
        m.setImc(calcularImc(m.getPeso(), m.getTalla()));
        if (m.getImc().compareTo(BigDecimal.valueOf(10)) < 0 || m.getImc().compareTo(BigDecimal.valueOf(100)) > 0) {
            throw ApiException.solicitudInvalida("El IMC resultante (" + m.getImc() + ") no es realista: revisa el peso y la talla.");
        }
        m.setNotas(limpiar(datos.notas()));
        Medicion guardada = mediciones.save(m);

        // Variación respecto de la medición anterior a esta en el historial
        Medicion anterior = null;
        for (Medicion otra : mediciones.findByPacienteIdOrderByFechaAscIdAsc(pacienteId)) {
            if (otra.getId().equals(guardada.getId())) break;
            anterior = otra;
        }
        return MedicionResponse.de(guardada, anterior);
    }

    // ---------- Plan alimenticio ----------

    // Del más reciente al más antiguo; el primero es el vigente
    @Transactional(readOnly = true)
    public List<PlanResponse> listarPlanes(Integer pacienteId, Usuario actual) {
        exigirLectura(pacienteId, actual);
        List<PlanAlimenticio> lista = planes.findByPacienteIdOrderByFechaDescIdDesc(pacienteId);
        List<PlanResponse> respuesta = new ArrayList<>();
        for (int i = 0; i < lista.size(); i++) {
            respuesta.add(PlanResponse.de(lista.get(i), i == 0));
        }
        return respuesta;
    }

    @Transactional
    public PlanResponse registrarPlan(Integer pacienteId, PlanRequest datos, Usuario actual) {
        Usuario paciente = exigirEscritura(pacienteId, actual);
        PlanAlimenticio plan = new PlanAlimenticio();
        plan.setPaciente(paciente);
        plan.setRegistradoPor(actual);
        plan.setFecha(leerFechaNoFutura(datos.fecha()));
        plan.setIndicaciones(datos.indicaciones().trim());
        PlanAlimenticio guardado = planes.save(plan);
        List<PlanAlimenticio> lista = planes.findByPacienteIdOrderByFechaDescIdDesc(pacienteId);
        boolean vigente = !lista.isEmpty() && lista.get(0).getId().equals(guardado.getId());
        return PlanResponse.de(guardado, vigente);
    }

    // IMC = peso (kg) / talla (m)², redondeado a un decimal
    public static BigDecimal calcularImc(BigDecimal pesoKg, BigDecimal tallaCm) {
        BigDecimal metros = tallaCm.divide(CIEN, 4, RoundingMode.HALF_UP);
        return pesoKg.divide(metros.multiply(metros), 1, RoundingMode.HALF_UP);
    }

    // ---------- Permisos (también los usa el plan alimenticio) ----------

    Usuario exigirLectura(Integer pacienteId, Usuario actual) {
        Usuario paciente = buscarPaciente(pacienteId);
        boolean esElPaciente = paciente.getId().equals(actual.getId());
        if (!esElPaciente && !citaService.esSuNutricionista(pacienteId, actual)) {
            throw ApiException.prohibido("Solo el paciente y su nutricionista pueden ver sus datos clínicos.");
        }
        return paciente;
    }

    Usuario exigirEscritura(Integer pacienteId, Usuario actual) {
        Usuario paciente = buscarPaciente(pacienteId);
        if (!citaService.esSuNutricionista(pacienteId, actual)) {
            throw ApiException.prohibido("Solo el nutricionista que atiende al paciente puede registrar sus datos clínicos.");
        }
        return paciente;
    }

    private Usuario buscarPaciente(Integer pacienteId) {
        return usuarios.findById(pacienteId)
                .orElseThrow(() -> ApiException.noEncontrado("No existe el paciente " + pacienteId + "."));
    }

    static LocalDate leerFechaNoFutura(String texto) {
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(texto);
        } catch (DateTimeParseException e) {
            throw ApiException.solicitudInvalida("La fecha " + texto + " no existe.");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw ApiException.solicitudInvalida("La fecha no puede ser futura.");
        }
        return fecha;
    }

    static String limpiar(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }
}
