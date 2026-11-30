package com.finanzas.app.balanceYEstadisticas.balance.application.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.BalanceGastosResponse;
import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

import lombok.RequiredArgsConstructor;

/*
 * BALANCE:
 * - total del dia
 * - lista de gastos con sus totales
 * 
 * */

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerBalanceGastoService {

    private final BalanceGastoQueryRepository repository;
    
    private final UsuarioAutenticado usuarioAutenticado;

    public BalanceGastosResponse ejecutar(
    		FiltroTipoPeriodo filtroFecha,
    		LocalDate fecha, 
    		LocalDate fechaDesde,
    		LocalDate fechaHasta
    		) {

    	Long usuarioId = usuarioAutenticado.obtenerId();
    	
        LocalDateTime fechaInicio;
        LocalDateTime fechaFin;
        
        switch (filtroFecha) {
			case DIARIO -> {
				fechaInicio = fecha.atStartOfDay(); // 2026-06-03T00:00:00
				fechaFin = fecha.plusDays(1).atStartOfDay(); // 2026-06-04T00:00:00
			}
			case MENSUAL -> {
				fechaInicio = fecha.withDayOfMonth(1).atStartOfDay();
				fechaFin = fecha.withDayOfMonth(1).plusMonths(1).atStartOfDay();
			}
			case ANUAL -> {
				fechaInicio = fecha.withDayOfYear(1).atStartOfDay();
				fechaFin = fecha.withDayOfYear(1).plusYears(1).atStartOfDay();
			}
			case PERSONALIZADO -> {
				fechaInicio = fechaDesde.atStartOfDay();
			    fechaFin = fechaHasta.plusDays(1).atStartOfDay();
			}
			default -> { throw ValidationException.of("Filtro de tipo de fecha invalido"); }
		}
        
        GastoResumenDto resumenActivos = repository.obtenerResumenGasto(usuarioId, fechaInicio, fechaFin, EstadoMovimiento.ACTIVO);
        GastoResumenDto resumenAnulados = repository.obtenerResumenGasto(usuarioId, fechaInicio, fechaFin, EstadoMovimiento.ANULADO);
        
        return new BalanceGastosResponse(
        		filtroFecha.name(),
        		fechaInicio,
        		fechaFin,
        		resumenActivos.cantidad(), 
        		resumenActivos.total(), 
        		resumenAnulados.cantidad(), 
        		resumenAnulados.total()
        		);
    }
}