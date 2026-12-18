package com.finanzas.app.analisis.estadisticas.application.dto.gastosRecurrentes;

import java.util.List;

public record SerieEvolucionGastoRecurrenteDto(
	    Long idConfiguracion,
	    String descripcion,
	    String estado,
	    List<PuntoEvolucionGastoRecurrenteDto> evolucion
	) {}