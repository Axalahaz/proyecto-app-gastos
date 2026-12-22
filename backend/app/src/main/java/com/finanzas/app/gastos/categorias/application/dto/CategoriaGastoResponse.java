package com.finanzas.app.gastos.categorias.application.dto;

import com.finanzas.app.shared.domain.enums.Origen;

import java.time.LocalDateTime;

import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;

public record CategoriaGastoResponse(
    Long id,
    String descripcion,
    Origen origen,
    boolean favorita,
    LocalDateTime fechaCreacion
) {
	
	public static CategoriaGastoResponse from(CategoriaGasto categoriaGasto) {
    	return new CategoriaGastoResponse(
    			categoriaGasto.getId(),
    			categoriaGasto.getDescripcion().value(),
    			categoriaGasto.getOrigen(),
    			categoriaGasto.isFavorita(),
    			categoriaGasto.getFechaCreacion().value()
    			);
    }
}