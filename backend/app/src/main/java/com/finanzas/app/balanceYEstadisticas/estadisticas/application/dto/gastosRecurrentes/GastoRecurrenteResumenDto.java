package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes;

import java.math.BigDecimal;

public record GastoRecurrenteResumenDto(
	    Long cantidad,
	    BigDecimal total
	) {
	
	public static GastoRecurrenteResumenDto crear(Long cantidad, BigDecimal total) {
		return new GastoRecurrenteResumenDto(cantidad, total);
	}
}