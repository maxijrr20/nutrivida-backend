package com.nutrivida.nutrivida_backend.util;

import java.text.Normalizer;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Lee los textos de días y jornada de un nutricionista ("Lunes a Viernes", "09:00 – 17:00")
// y calcula sus bloques de atención de 30 minutos. No depende de Spring: se prueba con JUnit simple.
public final class Jornada {

    public static final int MINUTOS_BLOQUE = 30;

    private static final Pattern RANGO_HORARIO = Pattern.compile("(\\d{2}:\\d{2}).*?(\\d{2}:\\d{2})");
    private static final List<DayOfWeek> SEMANA = List.of(DayOfWeek.values());

    private final Set<DayOfWeek> dias;
    private final LocalTime inicio;
    private final LocalTime fin;

    private Jornada(Set<DayOfWeek> dias, LocalTime inicio, LocalTime fin) {
        this.dias = dias;
        this.inicio = inicio;
        this.fin = fin;
    }

    // dias: "Lunes, Miércoles, Viernes" o "Lunes a Viernes" · horario: "09:00 – 17:00"
    public static Jornada de(String dias, String horario) {
        LocalTime inicio = null;
        LocalTime fin = null;
        Matcher rango = RANGO_HORARIO.matcher(horario == null ? "" : horario);
        if (rango.find()) {
            inicio = LocalTime.parse(rango.group(1));
            fin = LocalTime.parse(rango.group(2));
        }
        return new Jornada(leerDias(dias), inicio, fin);
    }

    public static Set<DayOfWeek> leerDias(String texto) {
        Set<DayOfWeek> resultado = EnumSet.noneOf(DayOfWeek.class);
        if (texto == null || texto.isBlank()) {
            return resultado;
        }
        String limpio = sinTildes(texto).toLowerCase(Locale.ROOT);
        for (String parte : limpio.split(",| y ")) {
            String[] extremos = parte.trim().split("\\s+a\\s+");
            DayOfWeek desde = dia(extremos[0]);
            if (desde == null) {
                continue;
            }
            if (extremos.length == 2 && dia(extremos[1]) != null) {
                DayOfWeek hasta = dia(extremos[1]);
                int i = SEMANA.indexOf(desde);
                while (true) {
                    DayOfWeek d = SEMANA.get(i % 7);
                    resultado.add(d);
                    if (d == hasta) break;
                    i++;
                }
            } else {
                resultado.add(desde);
            }
        }
        return resultado;
    }

    private static DayOfWeek dia(String palabra) {
        return switch (palabra.trim()) {
            case "lunes" -> DayOfWeek.MONDAY;
            case "martes" -> DayOfWeek.TUESDAY;
            case "miercoles" -> DayOfWeek.WEDNESDAY;
            case "jueves" -> DayOfWeek.THURSDAY;
            case "viernes" -> DayOfWeek.FRIDAY;
            case "sabado" -> DayOfWeek.SATURDAY;
            case "domingo" -> DayOfWeek.SUNDAY;
            default -> null;
        };
    }

    private static String sinTildes(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }

    public boolean atiende(LocalDate fecha) {
        return dias.contains(fecha.getDayOfWeek()) && inicio != null && fin != null && fin.isAfter(inicio);
    }

    public double horas() {
        if (inicio == null || fin == null || !fin.isAfter(inicio)) return 0;
        return (fin.toSecondOfDay() - inicio.toSecondOfDay()) / 3600.0;
    }

    public Set<DayOfWeek> getDias() { return dias; }

    // Bloques de 30 minutos que el profesional ofrece entre desde y hasta (ambos incluidos).
    // Los bloques que ya empezaron antes de "ahora" no se cuentan: ya no se pueden tomar.
    public List<LocalDateTime> bloques(LocalDate desde, LocalDate hasta, LocalDateTime ahora) {
        List<LocalDateTime> lista = new ArrayList<>();
        for (LocalDate f = desde; !f.isAfter(hasta); f = f.plusDays(1)) {
            if (!atiende(f)) continue;
            for (LocalTime h = inicio; h.isBefore(fin); h = h.plusMinutes(MINUTOS_BLOQUE)) {
                LocalDateTime bloque = LocalDateTime.of(f, h);
                if (!bloque.isBefore(ahora)) lista.add(bloque);
                if (h.plusMinutes(MINUTOS_BLOQUE).isBefore(h)) break; // no pasar de medianoche
            }
        }
        return lista;
    }
}
