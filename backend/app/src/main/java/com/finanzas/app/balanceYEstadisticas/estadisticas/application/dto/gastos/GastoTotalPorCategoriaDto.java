package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos;

import java.math.BigDecimal;

public record GastoTotalPorCategoriaDto (
		Long categoriaId,
		String nombreCategoria,
		BigDecimal totalActivos
) {}
