package com.nutrivida.nutrivida_backend.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumSet;

import org.junit.jupiter.api.Test;

// Pruebas unitarias de la lectura de días y jornada (sin base de datos ni Spring).
class JornadaTest {

    @Test
    void leeDiasSeparadosPorComaConTildes() {
        assertEquals(EnumSet.of(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY, DayOfWeek.SATURDAY),
                Jornada.leerDias("Martes, Jueves, Sábado"));
    }

    @Test
    void leeRangosDeDias() {
        assertEquals(EnumSet.range(DayOfWeek.MONDAY, DayOfWeek.FRIDAY), Jornada.leerDias("Lunes a Viernes"));
        assertEquals(EnumSet.range(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY), Jornada.leerDias("Martes a Viernes"));
    }

    @Test
    void calculaHorasYBloquesDeTreintaMinutos() {
        Jornada jornada = Jornada.de("Lunes a Viernes", "08:00 – 13:00");
        assertEquals(5.0, jornada.horas());
        // Semana del lunes 7 al domingo 13 de diciembre de 2026, vista el lunes a las 10:15:
        // el lunes quedan 10:30 a 12:30 (5 bloques) y de martes a viernes 10 bloques por día.
        assertEquals(45, jornada.bloques(LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 13),
                LocalDateTime.of(2026, 12, 7, 10, 15)).size());
    }

    @Test
    void sinHorarioNoOfreceBloques() {
        Jornada jornada = Jornada.de("Lunes", null);
        assertFalse(jornada.atiende(LocalDate.of(2026, 12, 7)));
        assertTrue(jornada.bloques(LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 7),
                LocalDateTime.of(2026, 12, 7, 0, 0)).isEmpty());
    }
}
