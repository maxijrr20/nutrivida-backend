package com.nutrivida.nutrivida_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nutrivida.nutrivida_backend.model.FichaClinica;

// Acceso a la tabla "ficha_clinica" (una ficha por paciente)
public interface FichaClinicaRepository extends JpaRepository<FichaClinica, Integer> {

    Optional<FichaClinica> findByPacienteId(Integer pacienteId);
}
