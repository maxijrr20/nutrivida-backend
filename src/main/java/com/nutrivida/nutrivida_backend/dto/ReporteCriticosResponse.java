package com.nutrivida.nutrivida_backend.dto;

import java.time.LocalDate;
import java.util.List;

// Ítems críticos = nutricionistas con poca disponibilidad real en los próximos días.
// Bloques de 30 minutos: ofertados según sus días y jornada, ocupados por citas activas.
public record ReporteCriticosResponse(
        LocalDate desde,
        LocalDate hasta,
        int umbralBloquesLibres,
        int umbralOcupacion,
        List<Item> items) {

    public record Item(
            String codigo,
            String nombre,
            String dias,
            String horario,
            double horasJornada,
            int bloquesOfertados,
            int bloquesOcupados,
            int bloquesDisponibles,
            double ocupacion,
            boolean critico,
            String motivo) {
    }
}
