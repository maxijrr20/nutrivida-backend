package com.nutrivida.nutrivida_backend.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nutrivida.nutrivida_backend.model.Cita;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    List<Cita> findAllByOrderByFechaAscHoraAsc();

    List<Cita> findByPacienteIdOrderByFechaAscHoraAsc(Integer pacienteId);

    // Citas de un período (reportes)
    List<Cita> findByFechaBetweenOrderByFechaAscHoraAsc(LocalDate desde, LocalDate hasta);

    // Agenda de un profesional
    List<Cita> findByNutricionistaIdOrderByFechaAscHoraAsc(Integer nutricionistaId);

    // ¿El paciente tiene alguna cita con el profesional vinculado a esta cuenta? (sirve para permisos sobre sus datos)
    boolean existsByPacienteIdAndNutricionistaCuentaId(Integer pacienteId, Integer usuarioId);

    // ¿Hay otra cita activa del mismo nutricionista en esa fecha y hora? (excluye la cita "idExcluir")
    @Query("""
            select count(c) > 0 from Cita c
            where c.nutricionista.id = :nutricionistaId and c.fecha = :fecha and c.hora = :hora
              and c.estado not in ('Cancelada', 'Rechazada') and c.id <> :idExcluir
            """)
    boolean horarioOcupado(@Param("nutricionistaId") Integer nutricionistaId, @Param("fecha") LocalDate fecha,
            @Param("hora") LocalTime hora, @Param("idExcluir") Integer idExcluir);

    // Citas por atender entre dos fechas que aún no tienen recordatorio (la hora exacta se revisa en el servicio)
    @Query("""
            select c from Cita c
            where c.estado in ('Pendiente', 'Confirmada', 'Reprogramada') and c.recordatorioEn is null
              and c.fecha between :desde and :hasta
            """)
    List<Cita> sinRecordatorio(@Param("desde") LocalDate desde, @Param("hasta") LocalDate hasta);

    // Citas por atender desde una fecha que ya tienen su recordatorio generado
    @Query("""
            select c from Cita c
            where c.estado in ('Pendiente', 'Confirmada', 'Reprogramada') and c.recordatorioEn is not null
              and c.fecha >= :desde
            order by c.fecha, c.hora
            """)
    List<Cita> conRecordatorio(@Param("desde") LocalDate desde);
}
