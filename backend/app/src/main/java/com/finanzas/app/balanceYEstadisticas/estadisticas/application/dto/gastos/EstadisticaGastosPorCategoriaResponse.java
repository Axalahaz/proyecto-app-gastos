package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record EstadisticaGastosPorCategoriaResponse(
		
    List<GastoTotalPorCategoriaDto> gastosPorCategoriaActivos
) {}