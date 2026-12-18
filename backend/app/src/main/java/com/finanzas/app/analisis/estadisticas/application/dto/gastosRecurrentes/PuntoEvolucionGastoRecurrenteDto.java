package com.finanzas.app.analisis.estadisticas.application.dto.gastosRecurrentes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PuntoEvolucionGastoRecurrenteDto(
	    LocalDateTime fecha,
	    BigDecimal total
	) {}