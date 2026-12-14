package com.finanzas.app.gastos.gastos.infrastructure;

import org.springframework.stereotype.Component;

import com.finanzas.app.gastos.gastos.domain.Gasto;
import com.finanzas.app.shared.domain.vo.CategoriaId;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.Money;
import com.finanzas.app.shared.domain.vo.UsuarioId;

@Component
public class GastoMapper {

	/**
     * Convierte el objeto de dominio en una entidad JPA.
     *
     * Los Value Objects se convierten a sus valores primitivos
     * para su persistencia en la base de datos.
     * Las validaciones de negocio se realizan previamente en el CU.
     */
    public GastoEntityJPA mapToEntity(Gasto gasto) {
    	
        return GastoEntityJPA.of(
        		gasto.getId(),
        		gasto.getUsuarioId().value(),
        		gasto.getImporte().value(),
        		gasto.getDescripcion().value(), 
        		gasto.getFechaPago().value(), 
        		Fecha.toPrimitive(gasto.getFechaModificacion()),
        		Fecha.toPrimitive(gasto.getFechaVencimientoRecurrente()), 
        		gasto.getEstado(),
        		gasto.getCategoriaGastoId().value(),
        		gasto.getConfGastoRecurrenteId()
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
    public Gasto mapToDomain(GastoEntityJPA entity) {
    	
    	return Gasto.reconstruir(
    			entity.getId(),
    			new UsuarioId(entity.getUsuarioId()),
    			new Money(entity.getImporte()),
    			new Descripcion(entity.getDescripcion()),
    			new Fecha(entity.getFechaPago()),
    			Fecha.of(entity.getFechaModificacion()),
    			Fecha.of(entity.getFechaVencimientoRecurrente()),
    			entity.getEstado(),
    			new CategoriaId(entity.getCategoriaGastoId()),
    			entity.getConfGastoRecurrenteId()
    			);
    }
    
}