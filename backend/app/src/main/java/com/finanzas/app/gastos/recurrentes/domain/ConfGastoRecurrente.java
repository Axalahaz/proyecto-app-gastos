package com.finanzas.app.gastos.recurrentes.domain;

import java.time.LocalDateTime;

import com.finanzas.app.shared.domain.enums.Frecuencia;
import com.finanzas.app.shared.domain.vo.CategoriaId;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.UsuarioId;
import com.finanzas.app.shared.exception.exceptionImpl.ConflictException;

import lombok.Getter;

/*
 * Configuracion utilizada como plantilla para registrar gastos recurrentes.
 * */
@Getter
public class ConfGastoRecurrente {

    private Long id;
    private UsuarioId usuarioId;
    private Descripcion descripcion;
    private CategoriaId categoriaGastoId;
    
    private PeriodicidadVO periodicidad;
    
    private EstadoConf estado;
    private Fecha fechaCreacion;
    private Fecha fechaModificacion;

    // ----------------------------------
    // CONSTRUCTOR
    
    private ConfGastoRecurrente(
    		Long id,
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		CategoriaId categoriaGastoId,
    		PeriodicidadVO periodicidad,
    		EstadoConf estado,
            Fecha fechaCreacion,
            Fecha fechaModificacion
    ) {
    	
        this.id = id;
        this.usuarioId = usuarioId;
        this.descripcion = descripcion;
        this.categoriaGastoId = categoriaGastoId;
        this.periodicidad = periodicidad;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
    }
    
    // ----------------------------------------------------
    // CREAR
    
    public static ConfGastoRecurrente crear(
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		CategoriaId categoriaGastoId,
            Frecuencia frecuencia,
            Integer diaVencimiento,
            Integer mesVencimiento,
            Fecha fechaCreacion
    ) {
    	PeriodicidadVO periodicidad =  new PeriodicidadVO(
				frecuencia,
				diaVencimiento,
				mesVencimiento
				);
    	
        return new ConfGastoRecurrente(
        		null,
        		usuarioId,
        		descripcion,
        		categoriaGastoId,
        		periodicidad,
        		EstadoConf.ACTIVA,
                fechaCreacion,
                null
        );
    }

    // ----------------------------------------------------
    // RECONSTRUIR
    
    public static ConfGastoRecurrente reconstruir(
    		Long id,
    		UsuarioId usuarioId,
    		Descripcion descripcion,
    		CategoriaId categoriaGastoId,
    		PeriodicidadVO periodicidad,
    		EstadoConf estado,
            Fecha fechaCreacion,
            Fecha fechaModificacion
    ) {
        return new ConfGastoRecurrente(
        		id,
        		usuarioId,
        		descripcion,
        		categoriaGastoId,
        		periodicidad,
        		estado,
                fechaCreacion,
                fechaModificacion
        );
    }
    
    // **********************************************************************************************
    // <<<<<<<< COMPORTAMIENTO DE DOMINIO >>>>>>>>>
    // **********************************************************************************************
    
    // ----------------------------------------------------
    // FRECUENCIA
    public boolean esAnual() {
        return this.periodicidad.getFrecuencia() == Frecuencia.ANUAL;
    }

    public boolean esMensual() {
        return this.periodicidad.getFrecuencia() == Frecuencia.MENSUAL;
    }

    // ----------------------------------------------------
    // ESTADO RECURRENCIA
    
    public void desactivar(Fecha fechaModificacion) {
    	validarConfRecurrenciaEstaActiva();
        this.estado = EstadoConf.INACTIVA;
        this.fechaModificacion = fechaModificacion;
    }

    public void activar(Fecha fechaModificacion) {
    	validarConfRecurrenciaEstaInactiva();
        this.estado = EstadoConf.ACTIVA;
        this.fechaModificacion = fechaModificacion;
    }
    
    public boolean estaActiva() {
        return this.estado.equals(EstadoConf.ACTIVA);
    }
    
    // ----------------------------------------------------
    // MODIFICAR PERIOCIDAD
    
    public void modificarPeriodicidad(
    		PeriodicidadVO periodicidadVO,
            Fecha ahora
        ) {
    	validarConfRecurrenciaEstaActiva();
    	
    	this.periodicidad = periodicidadVO;
    	this.fechaModificacion = ahora;
    }
    
    // ----------------------------------------------------
    // EDITAR

    public void editarDescripcion(
    		CategoriaId categoriaGastoId, 
    		Descripcion nuevaDescripcion,
    		Fecha ahora
    		) {

    	validarConfRecurrenciaEstaActiva();
    	if(categoriaGastoId != null) actualizarCategoria(categoriaGastoId);
    	if(nuevaDescripcion != null) actualizarDescripcion(nuevaDescripcion);

		this.fechaModificacion = ahora;
    }

    //*
    private void actualizarCategoria(CategoriaId categoriaGastoId) {
    	if (this.categoriaGastoId.equals(categoriaGastoId)) {
            return;
        }
        this.categoriaGastoId = categoriaGastoId;
    }
    
    private void actualizarDescripcion(Descripcion nuevaDescripcion) {
    	if (this.descripcion.equals(nuevaDescripcion)) {
			return;
		}
        this.descripcion = nuevaDescripcion;
    }

    // ----------------------------------------------------
    // VALIDACION
    // ----------------------------------------------------
    
    // VALIDACION DE ESTADO
    
    private void validarConfRecurrenciaEstaInactiva() {
    	if (this.estado == EstadoConf.ACTIVA)  {
            throw new ConflictException(
            		"No se puede operar sobre una recurrencia activa");
        }
    }
    
    public void validarConfRecurrenciaEstaActiva() {
    	if (this.estado == EstadoConf.INACTIVA)  {
            throw new ConflictException(
            		"No se puede operar sobre una recurrencia inactiva");
        }
    }
    
    // VALIDACION DE ELIMINACION EN EL DIA Y DENTRO DE UNA HORA    

    public void validarEliminacion(LocalDateTime tiempoActual) {
    	validarConfRecurrenciaEstaActiva();
    	LocalDateTime fechaCreacion = this.fechaCreacion.value();

    	if (tiempoActual.isBefore(fechaCreacion)
                || tiempoActual.isAfter(fechaCreacion.plusHours(1))) {
            throw new ConflictException(
                    "Solo se pueden eliminar Conf Recurrentes dentro de la primera hora desde su creación"
            );
        }
    }
    
    //****************
}