package com.nutrivida.nutrivida_backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.nutrivida.nutrivida_backend.dto.ReporteCriticosResponse;

// Pruebas unitarias de las reglas de los reportes (sin base de datos ni Spring).
class ReporteServiceTest {

    @Test
    void tasaDeInasistenciaEsNoAsistioSobreAsistenciasRegistradas() {
        assertEquals(Double.valueOf(25.0), ReporteService.tasaInasistencia(3, 1));
        assertEquals(Double.valueOf(33.3), ReporteService.tasaInasistencia(2, 1));
    }

    @Test
    void sinAsistenciasRegistradasLaTasaEsNula() {
        assertNull(ReporteService.tasaInasistencia(0, 0));
    }

    @Test
    void esCriticoConPocosBloquesLibres() {
        ReporteCriticosResponse.Item item = ReporteService.item("NUT002", "Nut. Prueba", "Martes", "09:00 – 14:00", 5, 20, 12);
        assertTrue(item.critico());
        assertEquals(8, item.bloquesDisponibles());
    }

    @Test
    void esCriticoConOcupacionAlta() {
        ReporteCriticosResponse.Item item = ReporteService.item("NUT002", "Nut. Prueba", "Martes", "09:00 – 14:00", 8, 100, 85);
        assertTrue(item.critico());
        assertEquals(85.0, item.ocupacion());
    }

    @Test
    void noEsCriticoConDisponibilidadHolgada() {
        assertFalse(ReporteService.item("NUT002", "Nut. Prueba", "Martes", "09:00 – 14:00", 8, 100, 20).critico());
    }
}
