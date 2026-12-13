package com.finanzas.app.shared.domain.vo;

import java.time.LocalDateTime;

import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

public record Fecha(LocalDateTime value) {

    public Fecha {
    	if (value == null) {
            throw ValidationException.of("La fecha es obligatoria");
        }
    }
    
    // ----------------------------------------------------
    // COMPARACION
    
    public boolean esAnteriorA(Fecha otra) {
    	if (otra == null) {
            throw ValidationException.of("La fecha de comparación es obligatoria");
        }
    	
        return this.value.isBefore(otra.value);
    }
    
    public boolean esPosteriorA(Fecha otra) {
        if (otra == null) {
            throw ValidationException.of("La fecha de comparación es obligatoria");
        }

        return this.value.isAfter(otra.value);
    }
    
    // ----------------------------------------------------
    // CONVERSION
    
    // Al recuperar de la BD y construir el dominio
    public static Fecha of(LocalDateTime value) {
		return value != null
    			? new Fecha(value)
    			: null;
	}

    // Al convertir el dominio para persistir o transformar a Response
    public static LocalDateTime toPrimitive(Fecha fecha) {
    	return fecha != null
    			? fecha.value()
    			: null;
    }
}