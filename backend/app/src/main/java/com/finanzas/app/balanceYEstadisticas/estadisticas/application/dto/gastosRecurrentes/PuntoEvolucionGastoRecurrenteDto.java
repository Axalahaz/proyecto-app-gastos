package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PuntoEvolucionGastoRecurrenteDto(
	    LocalDateTime fecha,
	    BigDecimal total
	) {}