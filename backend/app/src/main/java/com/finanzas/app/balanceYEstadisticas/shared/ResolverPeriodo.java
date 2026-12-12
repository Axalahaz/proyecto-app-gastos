package com.finanzas.app.balanceYEstadisticas.shared;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.PeriodoDto;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

@Component
public class ResolverPeriodo {

    public PeriodoDto resolver(
            FiltroTipoPeriodo tipoPeriodo,
            LocalDate fecha,
            LocalDate fechaDesde,
            LocalDate fechaHasta) {

        if (tipoPeriodo == null) {
        	throw ValidationException.of(
                "El tipo de período es obligatorio."
            );
        }

        return switch (tipoPeriodo) {

            case DIARIO -> {
                validarFecha(fecha);

                yield new PeriodoDto(
                    fecha.atStartOfDay(),
                    fecha.plusDays(1).atStartOfDay(),
                    AgrupacionEvolucion.HORA
                );
            }

            case MENSUAL -> {
                validarFecha(fecha);

                LocalDate inicio = fecha.withDayOfMonth(1);

                yield new PeriodoDto(
                    inicio.atStartOfDay(),
                    inicio.plusMonths(1).atStartOfDay(),
                    AgrupacionEvolucion.DIA
                );
            }

            case ANUAL -> {
                validarFecha(fecha);

                LocalDate inicio = fecha.withDayOfYear(1);

                yield new PeriodoDto(
                    inicio.atStartOfDay(),
                    inicio.plusYears(1).atStartOfDay(),
                    AgrupacionEvolucion.MES
                );
            }

            case PERSONALIZADO -> {
                if (fechaDesde == null || fechaHasta == null) {
                	throw ValidationException.of(
                        "Debe indicar ambas fechas para el período personalizado."
                    );
                }

                if (fechaDesde.isAfter(fechaHasta)) {
                	throw ValidationException.of(
                        "La fecha desde no puede ser posterior a la fecha hasta."
                    );
                }

                yield new PeriodoDto(
                    fechaDesde.atStartOfDay(),
                    fechaHasta.plusDays(1).atStartOfDay(),
                    AgrupacionEvolucion.DIA
                );
            }
        };
    }

    // ----------------------------
    private void validarFecha(LocalDate fecha) {
        if (fecha == null) {
            throw ValidationException.of(
                "Debe indicar una fecha para el período seleccionado."
            );
        }
    }
}