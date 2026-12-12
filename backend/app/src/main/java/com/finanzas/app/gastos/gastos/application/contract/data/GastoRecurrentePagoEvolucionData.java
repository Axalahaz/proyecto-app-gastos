package com.finanzas.app.gastos.gastos.application.contract.data;

import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.Money;

public record GastoRecurrentePagoEvolucionData(
		Long id,
	    Long idConfiguracion,
	    Fecha fechaPagoRecurrente,
	    Money importe
	) {}