package com.nutrivida.nutrivida_backend.dto;

import java.math.BigDecimal;

import com.nutrivida.nutrivida_backend.model.Medicion;

// Una medición con la variación respecto de la sesión anterior (null en la primera medición)
public record MedicionResponse(
        Integer id,
        String fecha,              // "2026-12-07"
        BigDecimal peso,           // kg
        BigDecimal talla,          // cm
        BigDecimal cintura,        // cm (puede ser null)
        BigDecimal imc,
        String clasificacionImc,   // Bajo peso, Normal, Sobrepeso u Obesidad (OMS)
        BigDecimal variacionPeso,  // kg respecto de la medición anterior
        BigDecimal variacionImc,
        BigDecimal variacionCintura,
        String notas,
        String registradoPor) {

    public static MedicionResponse de(Medicion m, Medicion anterior) {
        return new MedicionResponse(m.getId(), m.getFecha().toString(), m.getPeso(), m.getTalla(), m.getCintura(),
                m.getImc(), clasificar(m.getImc()),
                diferencia(m.getPeso(), anterior == null ? null : anterior.getPeso()),
                diferencia(m.getImc(), anterior == null ? null : anterior.getImc()),
                diferencia(m.getCintura(), anterior == null ? null : anterior.getCintura()),
                m.getNotas(), m.getRegistradoPor() == null ? null : m.getRegistradoPor().getNombre());
    }

    // Clasificación del IMC en adultos según la OMS
    public static String clasificar(BigDecimal imc) {
        double valor = imc.doubleValue();
        if (valor < 18.5) return "Bajo peso";
        if (valor < 25) return "Normal";
        if (valor < 30) return "Sobrepeso";
        return "Obesidad";
    }

    private static BigDecimal diferencia(BigDecimal actual, BigDecimal anterior) {
        return actual == null || anterior == null ? null : actual.subtract(anterior);
    }
}
