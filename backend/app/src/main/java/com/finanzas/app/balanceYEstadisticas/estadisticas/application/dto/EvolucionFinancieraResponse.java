package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto;

import java.time.LocalDateTime;
import java.util.List;

public record EvolucionFinancieraResponse(
    String periodo,
    LocalDateTime fechaInicio,
    LocalDateTime fechaFin,
    List<EvolucionFinancieraDto> evolucion
) {}
