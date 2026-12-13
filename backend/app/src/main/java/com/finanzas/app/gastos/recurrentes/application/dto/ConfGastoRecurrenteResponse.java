package com.finanzas.app.gastos.recurrentes.application.dto;

import java.time.LocalDateTime;

import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrente;
import com.finanzas.app.shared.domain.vo.Fecha;

public record ConfGastoRecurrenteResponse(
    Long id,
    String descripcion,
    Long categoriaGastoId,
    String frecuencia,
    Integer diaVencimiento,
    Integer mesVencimiento,
    String estado,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaModificacion
) {
	
	public static ConfGastoRecurrenteResponse from(ConfGastoRecurrente gastoRecurrente) {
    	return new ConfGastoRecurrenteResponse(
    			gastoRecurrente.getId(), 
    			gastoRecurrente.getDescripcion().value(),
    			gastoRecurrente.getCategoriaGastoId().value(), 
    			gastoRecurrente.getPeriodicidad().frecuencia().name(),
        		gastoRecurrente.getPeriodicidad().diaVencimiento(),
        		gastoRecurrente.getPeriodicidad().mesVencimiento(),
        		gastoRecurrente.getEstado().name(),
        		gastoRecurrente.getFechaCreacion().value(), 
        		Fecha.toPrimitive(gastoRecurrente.getFechaModificacion())
        		);
    }
}