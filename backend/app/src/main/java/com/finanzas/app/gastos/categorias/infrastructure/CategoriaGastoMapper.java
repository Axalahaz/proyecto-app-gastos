package com.finanzas.app.gastos.categorias.infrastructure;

import org.springframework.stereotype.Component;

import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.UsuarioId;

@Component
public class CategoriaGastoMapper {

	/**
     * Convierte el objeto de dominio en una entidad JPA.
     *
     * Los Value Objects se convierten a sus valores primitivos
     * para su persistencia en la base de datos.
     * Las validaciones de negocio se realizan previamente en el CU.
     */
    public CategoriaGastoEntityJPA mapToEntity(CategoriaGasto categoriaGasto) {
    	
    	return CategoriaGastoEntityJPA.of(
    			categoriaGasto.getId(),
    			categoriaGasto.getUsuarioId().value(),
    			categoriaGasto.getDescripcion().value(),
    			categoriaGasto.getOrigen(),
    			categoriaGasto.isFavorita(),
    			categoriaGasto.getFechaCreacion().value()
    			);
    }

    /**
     * Reconstruye el objeto de dominio a partir de una entidad JPA.
     *
     * Los valores primitivos se convierten a sus respectivos Value Objects.
     * Los atributos obligatorios se construyen mediante sus constructores,
     * garantizando la validación de sus valores.
     * Los atributos opcionales utilizan métodos fábrica que permiten
     * conservar el null cuando no existe un valor en la base de datos.
     */
    public CategoriaGasto mapToDomain(CategoriaGastoEntityJPA entity) {
    	
    	return CategoriaGasto.reconstruir(
    			entity.getId(),
    			UsuarioId.of(entity.getUsuarioId()),
    			new Descripcion(entity.getDescripcion()),
    			entity.getOrigen(),
    			entity.isFavorita(),
    			new Fecha(entity.getFechaCreacion())
    			);
    }
    
}