package com.nutrivida.nutrivida_backend.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nutrivida.nutrivida_backend.config.OpenApiConfig;
import com.nutrivida.nutrivida_backend.dto.ReporteAtencionesResponse;
import com.nutrivida.nutrivida_backend.dto.ReporteCriticosResponse;
import com.nutrivida.nutrivida_backend.service.ReporteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

// Reportes del panel administrativo. Solo ADMIN (403 para otros roles, 401 sin token).
// Las respuestas traen conteos y datos de los profesionales, nunca datos personales ni clínicos de pacientes.
@RestController
@RequestMapping("/api/v1/reportes")
@SecurityRequirement(name = OpenApiConfig.BEARER)
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Reportes", description = "Atenciones por período, inasistencia y nutricionistas con poca disponibilidad")
@ApiResponse(responseCode = "401", description = "Token ausente, alterado o vencido")
@ApiResponse(responseCode = "403", description = "El rol no es ADMIN")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/atenciones")
    @Operation(summary = "Reporte de atenciones",
            description = "Solicitudes del período por estado y por mes, tasa de inasistencia "
                    + "(No asistió / (Atendida + No asistió)) y distribución por nutricionista. "
                    + "Sin fechas: desde hace 30 días hasta dentro de 30 días.")
    @ApiResponse(responseCode = "200", description = "Reporte del período")
    @ApiResponse(responseCode = "400", description = "Fecha inválida, \"hasta\" anterior a \"desde\" o período mayor a 366 días")
    public ReporteAtencionesResponse atenciones(
            @Parameter(description = "Fecha inicial (AAAA-MM-DD)", example = "2026-11-01") @RequestParam(required = false) String desde,
            @Parameter(description = "Fecha final (AAAA-MM-DD)", example = "2026-12-31") @RequestParam(required = false) String hasta) {
        return reporteService.atenciones(desde, hasta);
    }

    @GetMapping("/criticos")
    @Operation(summary = "Ítems críticos (disponibilidad real)",
            description = "Para cada nutricionista: bloques de 30 minutos que ofrece en los próximos días según sus días "
                    + "y jornada, cuántos ya están tomados por citas activas y cuántos quedan libres. Es crítico si le "
                    + "quedan 10 bloques libres o menos, o si su ocupación llega al 80 %.")
    @ApiResponse(responseCode = "200", description = "Nutricionistas ordenados: primero los críticos, luego por bloques libres")
    @ApiResponse(responseCode = "400", description = "\"dias\" fuera del rango 1 a 60")
    public ReporteCriticosResponse criticos(
            @Parameter(description = "Días a revisar desde hoy (1 a 60)", example = "14") @RequestParam(required = false) Integer dias) {
        return reporteService.criticos(dias);
    }
}
