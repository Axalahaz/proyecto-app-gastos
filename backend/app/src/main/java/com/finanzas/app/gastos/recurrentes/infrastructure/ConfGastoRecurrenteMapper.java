package com.finanzas.app.gastos.recurrentes.infrastructure;

import org.springframework.stereotype.Component;

import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrente;
import com.finanzas.app.gastos.recurrentes.domain.PeriodicidadVO;
import com.finanzas.app.shared.domain.vo.CategoriaId;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.UsuarioId;

@Component
public class ConfGastoRecurrenteMapper {

	/**
     * Convierte el objeto de dominio en una entidad JPA.
     *
     * Los Value Objects se convierten a sus valores primitivos
     * para su persistencia en la base de datos.
     * Las validaciones de negocio se realizan previamente en el CU.
     */
    public ConfGastoRecurrenteEntityJPA mapToEntity(ConfGastoRecurrente gastoRecurrente) {
    	
        return ConfGastoRecurrenteEntityJPA.of(
        		gastoRecurrente.getId(),
        		gastoRecurrente.getUsuarioId().value(),
        		gastoRecurrente.getDescripcion().value(), 
        		gastoRecurrente.getCategoriaGastoId().value(),
        		gastoRecurrente.getPeriodicidad().frecuencia(),
        		gastoRecurrente.getPeriodicidad().diaVencimiento(),
        		gastoRecurrente.getPeriodicidad().mesVencimiento(),
        		gastoRecurrente.getEstado(),
        		gastoRecurrente.getFechaCreacion().value(), 
        		Fecha.toPrimitive(gastoRecurrente.getFechaModificacion())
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
    public ConfGastoRecurrente mapToDomain(ConfGastoRecurrenteEntityJPA entity) {
    	
    	PeriodicidadVO periodicidad = new PeriodicidadVO(
    			entity.getFrecuencia(),
    			entity.getDiaVencimiento(),
    			entity.getMesVencimiento()
    			);
    	
    	return ConfGastoRecurrente.reconstruir(
    			entity.getId(),
    			new UsuarioId(entity.getUsuarioId()),
    			new Descripcion(entity.getDescripcion()),
    			new CategoriaId(entity.getCategoriaGastoId()),
    			periodicidad,
    			entity.getEstado(),
    			new Fecha(entity.getFechaCreacion()),
    			Fecha.of(entity.getFechaModificacion())
    			);
    }
    
}