package com.finanzas.app.analisis.shared;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.finanzas.app.analisis.shared.TipoMovimiento;

public record Movimiento(
	    Long id,
	    TipoMovimiento tipo,
	    BigDecimal monto,
	    LocalDate fecha,
	    String descripcion
	) {}