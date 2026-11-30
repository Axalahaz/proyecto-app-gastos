package com.finanzas.app.balanceYEstadisticas.shared;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.finanzas.app.balanceYEstadisticas.shared.TipoMovimiento;

public record Movimiento(
	    Long id,
	    TipoMovimiento tipo,
	    BigDecimal monto,
	    LocalDate fecha,
	    String descripcion
	) {}