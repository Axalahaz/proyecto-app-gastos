package com.finanzas.app.gastos.gastos.application.contract.data;

import com.finanzas.app.shared.domain.vo.Money;

public record GastoResumenData(
		Long cantidad,
		Money total
	    ) {}
