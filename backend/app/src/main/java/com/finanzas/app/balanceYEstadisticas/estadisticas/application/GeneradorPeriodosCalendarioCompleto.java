package com.finanzas.app.balanceYEstadisticas.estadisticas.application;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;

/*
 * Se completa el calendario, segun el dato: HORA, DIA, MES
 * segun el periodo seleccionado.
 * Se generan los datos faltantes para tener una tabla completa del periodo.
 *
 */

@Component
public class GeneradorPeriodosCalendarioCompleto {

    public List<LocalDateTime> generar(
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            AgrupacionEvolucion agrupacion) {
    	
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException(
                "Las fechas de inicio y fin son obligatorias"
            );
        }

        if (!fechaInicio.isBefore(fechaFin)) {
            throw new IllegalArgumentException(
                "La fecha de inicio debe ser anterior a la fecha de fin"
            );
        }

        if (agrupacion == null) {
            throw new IllegalArgumentException(
                "La agrupación es obligatoria"
            );
        }

        List<LocalDateTime> periodos = new ArrayList<>();

        LocalDateTime fechaActual = 
        		switch (agrupacion) {
        		 // comienza a las 00:00.
		            case HORA -> fechaInicio.toLocalDate().atStartOfDay(); 
		         // comienza a las 00:00 del primer día.
		            case DIA -> fechaInicio.toLocalDate().atStartOfDay(); 
		         // comienza el primer día del mes a las 00:00.
		            case MES -> fechaInicio.withDayOfMonth(1) 
		                                   .toLocalDate()
		                                   .atStartOfDay();
        };

        while (fechaActual.isBefore(fechaFin)) {

            periodos.add(fechaActual);

            fechaActual = switch (agrupacion) {
                case HORA -> fechaActual.plusHours(1);
                case DIA -> fechaActual.plusDays(1);
                case MES -> fechaActual.plusMonths(1);
            };
        }

        return periodos;
    }
}