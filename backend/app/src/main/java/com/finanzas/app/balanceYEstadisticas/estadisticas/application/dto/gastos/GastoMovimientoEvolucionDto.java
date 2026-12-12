package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GastoMovimientoEvolucionDto(
		Long id,
	    String descripcion,
	    LocalDateTime fechaCreacion,
	    BigDecimal importe
	) {}