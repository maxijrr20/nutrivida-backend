package com.nutrivida.nutrivida_backend.dto;

import com.nutrivida.nutrivida_backend.model.PlanAlimenticio;

// Plan alimenticio. "vigente" es true solo en el plan de fecha más reciente del paciente.
public record PlanResponse(
        Integer id,
        String fecha,          // "2026-12-07"
        String indicaciones,
        boolean vigente,
        String registradoPor) {

    public static PlanResponse de(PlanAlimenticio p, boolean vigente) {
        return new PlanResponse(p.getId(), p.getFecha().toString(), p.getIndicaciones(), vigente,
                p.getRegistradoPor() == null ? null : p.getRegistradoPor().getNombre());
    }
}
