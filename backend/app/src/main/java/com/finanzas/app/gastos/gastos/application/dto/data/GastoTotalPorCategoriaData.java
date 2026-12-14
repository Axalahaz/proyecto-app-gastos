package com.finanzas.app.gastos.gastos.application.dto.data;

import java.math.BigDecimal;

public record GastoTotalPorCategoriaData(
	Long categoriaId,
    BigDecimal total
) {}