package com.finanzas.app.analisis.estadisticas.application.dto;

import java.time.LocalDateTime;
import java.util.List;

public record EvolucionFinancieraResponse(
    String periodo,
    LocalDateTime fechaInicio,
    LocalDateTime fechaFin,
    List<EvolucionFinancieraDto> evolucion
) {}
