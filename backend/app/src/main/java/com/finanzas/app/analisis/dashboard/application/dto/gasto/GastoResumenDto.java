package com.finanzas.app.analisis.dashboard.application.dto.gasto;

import java.math.BigDecimal;

public record GastoResumenDto(
    Long cantidad,
    BigDecimal total
) {}