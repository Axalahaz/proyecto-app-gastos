package com.finanzas.app.gastos.gastos.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.finanzas.app.gastos.gastos.domain.Gasto;
import com.finanzas.app.shared.domain.vo.Fecha;

public record GastoResponse(
    Long id,
    Long usuarioId,
    BigDecimal importe,
    String descripcion,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaModificacion,
    LocalDateTime fechaVencimientoRecurrente,
    String estado,
    Long categoriaGastoId,
    Long confGastoRecurrenteId
) {
	
	public static GastoResponse from(Gasto gasto) {
    	return new GastoResponse(
    			gasto.getId(), 
    			gasto.getUsuarioId().value(), 
    			gasto.getImporte().value(),
        		gasto.getDescripcion().value(), 
        		gasto.getFechaPago().value(),
        		Fecha.toPrimitive(gasto.getFechaModificacion()),
        		Fecha.toPrimitive(gasto.getFechaVencimientoRecurrente()),
                gasto.getEstado().name(),
                gasto.getCategoriaGastoId().value(),
    			gasto.getConfGastoRecurrenteId()
       );
    }
}