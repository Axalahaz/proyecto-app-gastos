package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes;

import java.time.LocalDateTime;
import java.util.List;

public record EvolucionGastosRecurrentesResponse(
	    String periodo,
	    LocalDateTime fechaInicio,
	    LocalDateTime fechaFin,
	    
	    List<SerieEvolucionGastoRecurrenteDto> evolucion
	) {}