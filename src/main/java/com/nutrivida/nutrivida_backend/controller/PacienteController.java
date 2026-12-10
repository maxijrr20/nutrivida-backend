package com.nutrivida.nutrivida_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.nutrivida.nutrivida_backend.config.OpenApiConfig;
import com.nutrivida.nutrivida_backend.dto.FichaRequest;
import com.nutrivida.nutrivida_backend.dto.FichaResponse;
import com.nutrivida.nutrivida_backend.dto.MedicionRequest;
import com.nutrivida.nutrivida_backend.dto.MedicionResponse;
import com.nutrivida.nutrivida_backend.dto.PlanRequest;
import com.nutrivida.nutrivida_backend.dto.PlanResponse;
import com.nutrivida.nutrivida_backend.service.AuthService;
import com.nutrivida.nutrivida_backend.service.ClinicaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

// Datos clínicos del paciente. Todas las rutas exigen JWT (401 sin token).
// Ver: el propio paciente o su nutricionista. Registrar: solo su nutricionista. Cualquier otra cuenta: 403.
@RestController
@RequestMapping("/api/v1/pacientes/{id}")
@SecurityRequirement(name = OpenApiConfig.BEARER)
@Tag(name = "Datos clínicos", description = "Ficha clínica, mediciones y plan alimenticio del paciente")
@ApiResponse(responseCode = "401", description = "Token ausente, alterado o vencido")
@ApiResponse(responseCode = "403", description = "No es el paciente ni su nutricionista")
@ApiResponse(responseCode = "404", description = "No existe el paciente")
public class PacienteController {

    private final ClinicaService clinicaService;
    private final AuthService authService;

    public PacienteController(ClinicaService clinicaService, AuthService authService) {
        this.clinicaService = clinicaService;
        this.authService = authService;
    }

    @GetMapping("/ficha")
    @Operation(summary = "Ver la ficha clínica",
            description = "El paciente o su nutricionista. Si aún no tiene ficha, antecedentes y objetivo vienen vacíos.")
    @ApiResponse(responseCode = "200", description = "Ficha del paciente")
    public FichaResponse verFicha(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.verFicha(id, authService.usuarioActual(jwt));
    }

    @PutMapping("/ficha")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    @Operation(summary = "Guardar la ficha clínica",
            description = "Solo el nutricionista que atiende al paciente. Crea la ficha la primera vez y luego la actualiza.")
    @ApiResponse(responseCode = "200", description = "Ficha guardada")
    @ApiResponse(responseCode = "400", description = "Texto demasiado largo")
    public FichaResponse guardarFicha(@PathVariable Integer id, @Valid @RequestBody FichaRequest datos,
            @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.guardarFicha(id, datos, authService.usuarioActual(jwt));
    }

    @GetMapping("/mediciones")
    @Operation(summary = "Historial de mediciones",
            description = "De la más antigua a la más reciente, con IMC, su clasificación y la variación respecto de la sesión anterior.")
    @ApiResponse(responseCode = "200", description = "Lista de mediciones (vacía si no hay)")
    public List<MedicionResponse> listarMediciones(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.listarMediciones(id, authService.usuarioActual(jwt));
    }

    @PostMapping("/mediciones")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar una medición",
            description = "Solo el nutricionista que atiende al paciente. El IMC lo calcula el servidor: peso / (talla en m)².")
    @ApiResponse(responseCode = "201", description = "Medición registrada")
    @ApiResponse(responseCode = "400", description = "Fecha futura o valores fuera de rango")
    public MedicionResponse registrarMedicion(@PathVariable Integer id, @Valid @RequestBody MedicionRequest datos,
            @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.registrarMedicion(id, datos, authService.usuarioActual(jwt));
    }

    @GetMapping("/planes")
    @Operation(summary = "Planes alimenticios",
            description = "Del más reciente al más antiguo. El primero tiene vigente = true.")
    @ApiResponse(responseCode = "200", description = "Lista de planes (vacía si no hay)")
    public List<PlanResponse> listarPlanes(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.listarPlanes(id, authService.usuarioActual(jwt));
    }

    @PostMapping("/planes")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un plan alimenticio",
            description = "Solo el nutricionista que atiende al paciente. El plan de fecha más reciente queda como vigente.")
    @ApiResponse(responseCode = "201", description = "Plan registrado")
    @ApiResponse(responseCode = "400", description = "Fecha futura o indicaciones vacías")
    public PlanResponse registrarPlan(@PathVariable Integer id, @Valid @RequestBody PlanRequest datos,
            @AuthenticationPrincipal Jwt jwt) {
        return clinicaService.registrarPlan(id, datos, authService.usuarioActual(jwt));
    }
}
