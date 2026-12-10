package com.nutrivida.nutrivida_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nutrivida.nutrivida_backend.model.Medicion;

// Acceso a la tabla "medicion"
public interface MedicionRepository extends JpaRepository<Medicion, Integer> {

    // Historial del paciente, de la más antigua a la más reciente (para calcular la variación entre sesiones)
    List<Medicion> findByPacienteIdOrderByFechaAscIdAsc(Integer pacienteId);
}
