package com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto;

import java.math.BigDecimal;

public record GastoResumenDto(
    Long cantidad,
    BigDecimal total
) {}