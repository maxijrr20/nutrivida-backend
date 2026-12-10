package com.nutrivida.nutrivida_backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

// Guardar la ficha clínica de un paciente (solo su nutricionista)
public record FichaRequest(
        @Schema(example = "Hipertensión controlada. Alergia a los frutos secos. Camina 3 veces por semana.")
        @Size(max = 2000, message = "Los antecedentes pueden tener hasta 2000 caracteres.")
        String antecedentes,

        @Schema(example = "Bajar 5 kg en 3 meses")
        @Size(max = 300, message = "El objetivo puede tener hasta 300 caracteres.")
        String objetivo) {
}
