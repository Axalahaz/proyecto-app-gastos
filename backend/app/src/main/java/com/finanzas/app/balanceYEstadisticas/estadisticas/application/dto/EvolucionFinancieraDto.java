package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EvolucionFinancieraDto(
	    LocalDateTime fecha,
	    BigDecimal totalIngresos,
	    BigDecimal totalGastos
	) {}