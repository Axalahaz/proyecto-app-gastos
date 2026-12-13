package com.finanzas.app.gastos.gastos.application.dto.data;

import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.Money;

public record GastoMovimientoEvolucionData(
		Long id,
		Descripcion descripcion,
	    Fecha fechaCreacion,
	    Money importe
	) {}
