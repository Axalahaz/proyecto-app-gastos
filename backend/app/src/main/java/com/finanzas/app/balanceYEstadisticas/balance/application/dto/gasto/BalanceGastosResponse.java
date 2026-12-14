package com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BalanceGastosResponse(
    String periodo,
    LocalDateTime fechaInicio,
    LocalDateTime fechaFin,
    
    Long cantidadActivos,
    BigDecimal totalActivos,
    
    Long cantidadAnulados,
    BigDecimal totalAnulados
) {}