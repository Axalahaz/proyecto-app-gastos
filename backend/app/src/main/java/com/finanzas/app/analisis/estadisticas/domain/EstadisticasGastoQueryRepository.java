package com.finanzas.app.analisis.estadisticas.domain;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.analisis.estadisticas.application.dto.gastos.GastoMovimientoEvolucionDto;
import com.finanzas.app.analisis.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.analisis.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoEvolucionDto;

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
	
	List<GastoRecurrentePagoEvolucionDto> obtenerPagosRecurrentesEvolucion(
	        Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	    );
	
}