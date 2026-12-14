package com.finanzas.app.gastos.gastos.application.dto.data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GastoRecurrentePagoEvolucionData(
		Long id,
	    Long idConfiguracion,
	    LocalDateTime fechaVencimientoRecurrente,
	    BigDecimal importe
	) {}