package com.finanzas.app.gastos.recurrentes.domain;

import com.finanzas.app.shared.domain.enums.Frecuencia;
import com.finanzas.app.shared.exception.exceptionImpl.ConflictException;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

import lombok.Getter;

@Getter
public class PeriodicidadVO {

    private final Frecuencia frecuencia;
    private final Integer diaVencimiento;
    private final Integer mesVencimiento;

    public PeriodicidadVO(
            Frecuencia frecuencia,
            Integer diaVencimiento,
            Integer mesVencimiento
    ) {
        validarFrecuencia(frecuencia);
        validarPeriodicidad(
                frecuencia,
                diaVencimiento,
                mesVencimiento
        );

        this.frecuencia = frecuencia;
        this.diaVencimiento = diaVencimiento;
        this.mesVencimiento = mesVencimiento;
    }

    // ----------------------
    private void validarFrecuencia(Frecuencia frecuencia) {
        if (frecuencia == null) {
            throw ValidationException.of(
                    "La frecuencia (MENSUAL/ANUAL) es obligatoria");
        }
    }
    
    // ----------------------
    private void validarPeriodicidad(
            Frecuencia frecuencia,
            Integer dia,
            Integer mes
    ) {
    	validarDia(dia);

    	if (frecuencia == Frecuencia.ANUAL) {
            validarMes(mes);
        }
    	
    	if (frecuencia == Frecuencia.MENSUAL &&
   			 mes != null) {
        	throw new ConflictException(
            		"Solo los gastos anuales pueden tener mes");
        }
    }

    // ----------------------
    private void validarDia(Integer dia) {
    	if (dia == null) {
            throw ValidationException.of(
                    "El dia es obligatorio");
        }
        if (dia < 1 || dia > 31) {
            throw ValidationException.of(
                    "El día debe estar entre 1 y 31");
        }
    }

    private void validarMes(Integer mes) {
    	if (mes == null) {
            throw ValidationException.of(
                    "El mes es obligatorio para frecuencia anual");
        }
        if (mes < 1 || mes > 12) {
            throw ValidationException.of(
                    "El mes debe estar entre 1 y 12");
        }
    }
}