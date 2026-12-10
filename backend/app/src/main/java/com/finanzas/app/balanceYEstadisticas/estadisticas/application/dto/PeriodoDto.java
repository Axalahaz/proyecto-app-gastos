package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto;

import java.time.LocalDateTime;

public record PeriodoDto(
	    LocalDateTime fechaInicio,
	    LocalDateTime fechaFin,
	    AgrupacionEvolucion agrupacion
	) {}
