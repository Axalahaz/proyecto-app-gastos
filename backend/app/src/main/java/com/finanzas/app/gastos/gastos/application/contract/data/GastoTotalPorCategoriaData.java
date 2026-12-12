package com.finanzas.app.gastos.gastos.application.contract.data;

import com.finanzas.app.shared.domain.vo.CategoriaId;
import com.finanzas.app.shared.domain.vo.Money;

public record GastoTotalPorCategoriaData(
	CategoriaId categoriaId,
    Money total
) {}