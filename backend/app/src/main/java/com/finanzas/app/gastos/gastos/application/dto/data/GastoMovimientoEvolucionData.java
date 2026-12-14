package com.finanzas.app.gastos.gastos.application.dto.data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GastoMovimientoEvolucionData(
		Long id,
		String descripcion,
		LocalDateTime fechaCreacion,
	    BigDecimal importe
	) {}
