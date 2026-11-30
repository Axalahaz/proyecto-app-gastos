package com.finanzas.app.gastos.recurrentes.presentation.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EditarConfGastoRecurrenteSinPeriodicidadRequest (

	@Size(max = 20, message = "La descripción debe tener Max 20 caracteres")
    String descripcion,
    
    @Positive(message = "El id de categoría de gasto debe ser positivo")
    Long categoriaGastoId
	
) {}
