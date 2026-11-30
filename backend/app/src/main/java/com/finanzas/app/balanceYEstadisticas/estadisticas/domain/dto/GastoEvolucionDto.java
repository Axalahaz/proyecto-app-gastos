package com.finanzas.app.balanceYEstadisticas.estadisticas.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GastoEvolucionDto(
		Long id,
	    LocalDateTime fecha,
	    BigDecimal total
	) {}
