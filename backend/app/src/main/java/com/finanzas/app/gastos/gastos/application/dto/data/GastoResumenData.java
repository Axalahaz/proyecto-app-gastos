package com.finanzas.app.gastos.gastos.application.dto.data;

import com.finanzas.app.shared.domain.vo.Money;

public record GastoResumenData(
		Long cantidad,
		Money total
	    ) {}
