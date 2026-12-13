package com.finanzas.app.shared.domain.vo;

import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

public record UsuarioId(Long value) {
	
    public UsuarioId {
        if (value == null || value <= 0) {
            throw ValidationException.of("El usuario debe ser válido");
        }
    }
    
    // ----------------------------------------------------
    // CONVERSION
    
    // Al recuperar de la BD y construir el dominio
    public static UsuarioId of(Long value) {
		return value != null
    			? new UsuarioId(value)
    			: null;
	}
    
    // Al convertir el dominio para persistir o transformar a Response
    public static Long toPrimitive(UsuarioId value) {
    	return value != null
    			? value.value()
    			: null;
    }
}