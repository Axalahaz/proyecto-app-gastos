package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.GeneradorPeriodosEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.EvolucionFinancieraDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.EvolucionFinancieraResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.dto.GastoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

import lombok.RequiredArgsConstructor;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEvolucionFinancieraService {

    private final EstadisticasGastoQueryRepository repository;
    
    private final GeneradorPeriodosEvolucion generadorPeriodosEvolucion;

    public EvolucionFinancieraResponse ejecutar(
    		FiltroTipoPeriodo filtroPeriodo,
    		LocalDate fecha, 
    		LocalDate fechaDesde,
    		LocalDate fechaHasta
    		) {

    	validarFiltro(filtroPeriodo, fecha, fechaDesde, fechaHasta);
    	
        LocalDateTime fechaInicio;
        LocalDateTime fechaFin;
        AgrupacionEvolucion agrupacion;
        
        switch (filtroPeriodo) {
			case DIARIO -> {
				fechaInicio = fecha.atStartOfDay(); // 2026-06-03T00:00:00
				fechaFin = fecha.plusDays(1).atStartOfDay(); // 2026-06-04T00:00:00
				agrupacion = AgrupacionEvolucion.HORA;
			}
			case MENSUAL -> {
				fechaInicio = fecha.withDayOfMonth(1).atStartOfDay();
				fechaFin = fecha.withDayOfMonth(1).plusMonths(1).atStartOfDay();
				agrupacion = AgrupacionEvolucion.DIA;
			}
			case ANUAL -> {
				fechaInicio = fecha.withDayOfYear(1).atStartOfDay();
				fechaFin = fecha.withDayOfYear(1).plusYears(1).atStartOfDay();
				agrupacion = AgrupacionEvolucion.MES;
			}
			case PERSONALIZADO -> {
				fechaInicio = fechaDesde.atStartOfDay();
			    fechaFin = fechaHasta.plusDays(1).atStartOfDay();
			    agrupacion = AgrupacionEvolucion.HORA;
			}
			default -> { throw ValidationException.of("Filtro de tipo de fecha invalido"); }
		}
        
        // Solo activos
        List<GastoEvolucionDto> listaGastos =
                repository.obtenerEvolucionGastos(fechaInicio, fechaFin, agrupacion);
        
        List<LocalDateTime> periodos = generadorPeriodosEvolucion.generar(fechaInicio, fechaFin, agrupacion);
        
        List<EvolucionFinancieraDto> listaCompleta = completarEvolucion(periodos, listaGastos);
        
        return new EvolucionFinancieraResponse(
        		filtroPeriodo.name(),
        		fechaInicio,
        		fechaFin,
        		listaCompleta
        );
    }
    
    // ------------------------------------------------------------------------
    private List<EvolucionFinancieraDto> completarEvolucion(
            List<LocalDateTime> periodos,
            List<GastoEvolucionDto> gastos
            ) {

        Map<LocalDateTime, BigDecimal> gastosPorPeriodo = gastos.stream()
            .collect(Collectors.toMap(
                GastoEvolucionDto::fecha,
                GastoEvolucionDto::total
            ));

        return periodos.stream()
            .map(fecha -> new EvolucionFinancieraDto(
                fecha,
                BigDecimal.ZERO,
                gastosPorPeriodo.getOrDefault(fecha, BigDecimal.ZERO)
            ))
            .toList();
    }
    
    private void validarFiltro(
            FiltroTipoPeriodo tipoPeriodo,
            LocalDate fecha,
            LocalDate fechaDesde,
            LocalDate fechaHasta) {

        if (tipoPeriodo == null) {
            throw new IllegalArgumentException(
                "El tipo de período es obligatorio"
            );
        }

        if (tipoPeriodo == FiltroTipoPeriodo.PERSONALIZADO) {

            if (fechaDesde == null || fechaHasta == null) {
                throw new IllegalArgumentException(
                    "Las fechas desde y hasta son obligatorias"
                );
            }

            if (fechaDesde.isAfter(fechaHasta)) {
                throw new IllegalArgumentException(
                    "La fecha desde no puede ser posterior a la fecha hasta"
                );
            }

        } else if (fecha == null) {
            throw new IllegalArgumentException(
                "La fecha de referencia es obligatoria"
            );
        }
    }
}