package com.finanzas.app.balanceYEstadisticas.estadisticas.domain;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoMovimientoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoDto;

// READ MODEL

public interface EstadisticasGastoQueryRepository {

	// ---------------------------------------------------------------
	// TOTAL GASTOS POR CATEGORIA (activos)
	
	List<GastoTotalPorCategoriaDto> obtenerTotalPorCategoria(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin);
	
	// ---------------------------------------------------------------
	// LISTA GASTOS (activos)
	
	List<GastoMovimientoEvolucionDto> obtenerGastosMovimientoEvolucion(
			Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	        );

	// ---------------------------------------------------------------
	// LISTA PAGOS RECURRENTES (activos)
	
	List<GastoRecurrentePagoDto> obtenerPagosRecurrentes(
	        Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	    );
	
}