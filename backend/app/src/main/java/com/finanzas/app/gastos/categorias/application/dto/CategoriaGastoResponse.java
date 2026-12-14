package com.finanzas.app.gastos.categorias.application.dto;

import java.time.LocalDateTime;

import com.finanzas.app.shared.domain.enums.TipoObjeto;
import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;

public record CategoriaGastoResponse(
    Long id,
    String descripcion,
    TipoObjeto tipo,
    LocalDateTime fechaCreacion
) {
	
	public static CategoriaGastoResponse from(CategoriaGasto categoriaGasto) {
    	return new CategoriaGastoResponse(
    			categoriaGasto.getId(),
    			categoriaGasto.getDescripcion().value(),
    			categoriaGasto.getTipo(),
    			categoriaGasto.getFechaCreacion().value()
    			);
    }
}