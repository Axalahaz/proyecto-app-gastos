package com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes;

import java.util.List;

public record SerieEvolucionGastoRecurrenteDto(
	    Long idConfiguracion,
	    String descripcion,
	    String estado,
	    List<PuntoEvolucionGastoRecurrenteDto> evolucion
	) {}