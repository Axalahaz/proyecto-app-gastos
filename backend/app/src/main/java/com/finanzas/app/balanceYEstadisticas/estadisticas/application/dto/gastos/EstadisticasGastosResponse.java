package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos;

import java.time.LocalDateTime;
import java.util.List;

public record EstadisticasGastosResponse(
    String periodo,
    LocalDateTime fechaInicio,
    LocalDateTime fechaFin,
    List<GastoTotalPorCategoriaDto> gastosPorCategoria
) {}