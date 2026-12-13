package com.finanzas.app.gastos.categorias.application.dto;

import java.time.LocalDateTime;

import com.finanzas.app.shared.domain.enums.TipoObjeto;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;

public record CategoriaGastoResponse(
    Long id,
    String nombre,
    TipoObjeto tipo,
    LocalDateTime fechaCreacion
) {
	
	public static CategoriaGastoResponse from(CategoriaGasto categoriaGasto) {
    	return new CategoriaGastoResponse(
    			categoriaGasto.getId(),
    			categoriaGasto.getNombre(),
    			categoriaGasto.getTipo(),
    			Fecha.toPrimitive(categoriaGasto.getFechaCreacion())
    			);
    }
}