package com.nutrivida.nutrivida_backend.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

// Reporte de atenciones de un período. Solo trae conteos: ningún nombre, RUT ni dato clínico de pacientes.
// tasaInasistencia = No asistió / (Atendida + No asistió) en porcentaje; null si aún no hay asistencias registradas.
public record ReporteAtencionesResponse(
        LocalDate desde,
        LocalDate hasta,
        long totalSolicitudes,
        Map<String, Long> porEstado,
        long atendidas,
        long noAsistio,
        Double tasaInasistencia,
        List<Periodo> porMes,
        List<PorNutricionista> porNutricionista) {

    // mes en formato AAAA-MM
    public record Periodo(String mes, long solicitudes, long atendidas, long noAsistio) {
    }

    public record PorNutricionista(String codigo, String nombre, long solicitudes, long atendidas, long noAsistio,
            Double tasaInasistencia) {
    }
}
