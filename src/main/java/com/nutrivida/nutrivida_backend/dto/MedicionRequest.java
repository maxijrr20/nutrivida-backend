package com.nutrivida.nutrivida_backend.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Registrar una medición del paciente (solo su nutricionista). El IMC no se envía: lo calcula el servidor.
public record MedicionRequest(
        @Schema(example = "2026-12-07")
        @NotBlank(message = "La fecha es obligatoria.")
        @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La fecha debe tener el formato AAAA-MM-DD.")
        String fecha,

        @Schema(description = "Peso en kg", example = "72.5")
        @NotNull(message = "El peso es obligatorio.")
        @DecimalMin(value = "2.0", message = "El peso debe ser de al menos 2 kg.")
        @DecimalMax(value = "400.0", message = "El peso no puede superar los 400 kg.")
        @Digits(integer = 3, fraction = 1, message = "El peso admite un decimal (ej: 72.5).")
        BigDecimal peso,

        @Schema(description = "Talla en cm", example = "165")
        @NotNull(message = "La talla es obligatoria.")
        @DecimalMin(value = "40.0", message = "La talla debe ser de al menos 40 cm.")
        @DecimalMax(value = "250.0", message = "La talla no puede superar los 250 cm.")
        @Digits(integer = 3, fraction = 1, message = "La talla admite un decimal (ej: 165.5).")
        BigDecimal talla,

        @Schema(description = "Circunferencia de cintura en cm (opcional)", example = "88")
        @DecimalMin(value = "20.0", message = "La cintura debe ser de al menos 20 cm.")
        @DecimalMax(value = "250.0", message = "La cintura no puede superar los 250 cm.")
        @Digits(integer = 3, fraction = 1, message = "La cintura admite un decimal (ej: 88.5).")
        BigDecimal cintura,

        @Schema(example = "Buena adherencia al plan.")
        @Size(max = 500, message = "Las notas pueden tener hasta 500 caracteres.")
        String notas) {
}
