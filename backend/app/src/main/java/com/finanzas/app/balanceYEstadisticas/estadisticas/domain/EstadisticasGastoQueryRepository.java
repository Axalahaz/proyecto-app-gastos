package com.finanzas.app.balanceYEstadisticas.estadisticas.domain;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrenteResumenDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.dto.GastoEvolucionDto;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

// READ MODEL

public interface EstadisticasGastoQueryRepository {

	// ---------------------------------------------------------------
	// TOTAL GASTOS POR CATEGORIA (activos)
	
	List<GastoTotalPorCategoriaDto> obtenerTotalPorCategoria(
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin);
	
	// ---------------------------------------------------------------
	// EVOLUCION GASTOS (activos)
	
	List<GastoEvolucionDto> obtenerEvolucionGastos(
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin,
	        AgrupacionEvolucion agrupacion
	    );

	
	
	
	
	
	
	// ---------------------------------------------------------------
	// TOTAL PAGOS POR FECHA 
	
	GastoRecurrenteResumenDto obtenerResumenPagos(
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin, 
			String filtroEstadoMov);
	
	// ---------------------------------------------------------------
	// DETALLE PAGOS RECURRENTES POR FECHA
	
	List<GastoRecurrentesPagosDto> obtenerDetallePagosRealizados(
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin, List<EstadoMovimiento> estados, List<Boolean> recurrente);
	
}