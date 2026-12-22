package com.finanzas.app.gastos.categorias.domain;

import java.time.LocalDateTime;

import com.finanzas.app.shared.domain.enums.Origen;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.UsuarioId;
import com.finanzas.app.shared.exception.exceptionImpl.ConflictException;

import lombok.Getter;

@Getter
public class CategoriaGasto {

    private Long id;
    private UsuarioId usuarioId;
    private Descripcion descripcion;
    private Origen origen;
    private boolean favorita;
    private Fecha fechaCreacion;
    
    // ----------------------------------
    // CONSTRUCTOR

    private CategoriaGasto(
    		Long id,
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		Origen origen,
    		boolean favorita,
    		Fecha fechaCreacion
    		) {

        this.id = id;
        this.usuarioId = usuarioId;
        this.descripcion = descripcion;
        this.origen = origen;
        this.favorita = favorita;
        this.fechaCreacion = fechaCreacion;
    }
    
    // ----------------------------------
    // CREAR
    
    public static CategoriaGasto crear(
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		Origen origen,
    		boolean favorita,
    		Fecha fechaCreacion
    		) {
    	return new CategoriaGasto(
    			null, 
    			usuarioId,
    			descripcion, 
    			origen, 
    			favorita,
    			fechaCreacion
    	);
    }

    // ----------------------------------
    // RECONSTRUIR
    
    public static CategoriaGasto reconstruir(
    		Long id,
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		Origen origen,
    		boolean favorita,
    		Fecha fechaCreacion
    		) {
    	return new CategoriaGasto(
    			id, 
    			usuarioId,
    			descripcion, 
    			origen, 
    			favorita,
    			fechaCreacion
    			);
    }

    // ----------------------------------
    // MODIFICAR

    public void actualizarDescripcion(Descripcion nuevaDescripcion) {
    	validarEsOrigenUsuario();
    	if (this.descripcion.equals(nuevaDescripcion)) {
			return;
		}
    	this.descripcion = nuevaDescripcion;
    }
    
    public void editarFavorita(boolean nuevaFavorita) {
    	this.favorita = nuevaFavorita;
    }
    
    // ----------------------------------
    // VALIDACIONES
    
    public void validarEsOrigenUsuario() {
        if(this.origen == Origen.SISTEMA) {
    		throw new ConflictException(
    				"No se puede operar en una Categoria de Gasto propia del sistema");
    	}
    }
    
    //****************
    //!!!!!!!! VALIDACION DE EN EL DIA Y DENTRO DE UNA HORA    
    
    public void validarEliminacion(LocalDateTime tiempoActual) {
    	validarEsOrigenUsuario();
    	LocalDateTime fechaCreacion = this.fechaCreacion.value();
    	
    	if (tiempoActual.isBefore(fechaCreacion)
                || tiempoActual.isAfter(fechaCreacion.plusHours(1))) {
            throw new ConflictException(
                    "Solo se puede eliminar categoria dentro de la primera hora desde su creación"
            );
        }
    }
}