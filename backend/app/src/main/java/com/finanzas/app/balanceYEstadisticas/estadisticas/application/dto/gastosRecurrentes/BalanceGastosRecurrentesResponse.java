package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BalanceGastosRecurrentesResponse  (
	
	String periodo,
    LocalDateTime fechaInicio,
    LocalDateTime fechaFin,
    long cantidadActivos,
    BigDecimal totalActivos,
    long cantidadAnulados,
    BigDecimal totalAnulados,
	List<GastoRecurrentesPagosDto> porPagos
	
) {}
