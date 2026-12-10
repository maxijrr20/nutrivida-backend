package com.nutrivida.nutrivida_backend.dto;

import java.time.format.DateTimeFormatter;

import com.nutrivida.nutrivida_backend.model.FichaClinica;
import com.nutrivida.nutrivida_backend.model.Usuario;

// Ficha clínica del paciente. Si todavía no tiene ficha, antecedentes y objetivo vienen en null.
public record FichaResponse(
        Integer pacienteId,
        String paciente,
        String rut,
        String antecedentes,
        String objetivo,
        String actualizadoPor,
        String actualizadoEn) {   // "07-12-2026 18:30"

    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static FichaResponse de(FichaClinica f) {
        return new FichaResponse(f.getPaciente().getId(), f.getPaciente().getNombre(), f.getPaciente().getRut(),
                f.getAntecedentes(), f.getObjetivo(),
                f.getActualizadoPor() == null ? null : f.getActualizadoPor().getNombre(),
                f.getActualizadoEn() == null ? null : f.getActualizadoEn().format(FECHA_HORA));
    }

    public static FichaResponse vacia(Usuario paciente) {
        return new FichaResponse(paciente.getId(), paciente.getNombre(), paciente.getRut(), null, null, null, null);
    }
}
