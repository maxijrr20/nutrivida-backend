package com.nutrivida.nutrivida_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nutrivida.nutrivida_backend.model.PlanAlimenticio;

// Acceso a la tabla "plan_alimenticio"
public interface PlanAlimenticioRepository extends JpaRepository<PlanAlimenticio, Integer> {

    // Del más reciente al más antiguo: el primero es el plan vigente
    List<PlanAlimenticio> findByPacienteIdOrderByFechaDescIdDesc(Integer pacienteId);
}
