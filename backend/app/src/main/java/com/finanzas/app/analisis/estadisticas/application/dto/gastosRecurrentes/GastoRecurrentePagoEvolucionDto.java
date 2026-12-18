package com.finanzas.app.analisis.estadisticas.application.dto.gastosRecurrentes;

import java.math.BigDecimal;


import java.time.LocalDateTime;

public record GastoRecurrentePagoEvolucionDto(
    Long idConfiguracion,
    String descripcionConf,
    LocalDateTime fecha,
    BigDecimal importe,
    String estadoConf
) {}