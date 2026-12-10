package com.nutrivida.nutrivida_backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Registrar un plan alimenticio para el paciente (solo su nutricionista)
public record PlanRequest(
        @Schema(example = "2026-12-07")
        @NotBlank(message = "La fecha es obligatoria.")
        @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La fecha debe tener el formato AAAA-MM-DD.")
        String fecha,

        @Schema(example = "Desayuno: avena con fruta. Almuerzo: legumbres 3 veces por semana. Agua: 2 litros al día.")
        @NotBlank(message = "Las indicaciones son obligatorias.")
        @Size(max = 4000, message = "Las indicaciones pueden tener hasta 4000 caracteres.")
        String indicaciones) {
}
