package com.finanzas.app.analisis.estadisticas.application.dto;

import java.time.LocalDateTime;

public record PeriodoDto(
	    LocalDateTime fechaInicio,
	    LocalDateTime fechaFin,
	    AgrupacionEvolucion agrupacion
	) {}
