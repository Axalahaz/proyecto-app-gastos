package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AgrupacionEvolucion {

    HORA("hour"),
    DIA("day"),
    MES("month");

    private final String unidadPostgres;
}