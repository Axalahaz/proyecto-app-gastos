package com.finanzas.app.analisis.estadisticas.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EvolucionFinancieraDto(
	    LocalDateTime fecha,
	    BigDecimal totalIngresos,
	    BigDecimal totalGastos
	) {}