package com.finanzas.app.analisis.balance.application.dto.gasto;

import java.math.BigDecimal;

public record GastoResumenDto(
    Long cantidad,
    BigDecimal total
) {}