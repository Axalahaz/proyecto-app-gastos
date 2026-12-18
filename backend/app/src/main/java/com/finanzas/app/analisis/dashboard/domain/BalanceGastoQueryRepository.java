package com.finanzas.app.analisis.dashboard.domain;

import java.time.LocalDateTime;

import com.finanzas.app.analisis.dashboard.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

// READ MODEL

public interface BalanceGastoQueryRepository {

	// ---------------------------------------------------------------
	// TOTAL GASTOS POR PERIODO (Activos e anulados)
	
	GastoResumenDto obtenerResumenGasto(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin,
			EstadoMovimiento filtroEstadoMov);
	
}