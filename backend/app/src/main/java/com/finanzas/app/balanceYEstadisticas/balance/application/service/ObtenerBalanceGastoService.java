package com.finanzas.app.balanceYEstadisticas.balance.application.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.BalanceGastosResponse;
import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.PeriodoDto;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.balanceYEstadisticas.shared.ResolverPeriodo;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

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
    
    private final ResolverPeriodo resolverPeriodo;
    
    private final UsuarioAutenticado usuarioAutenticado;

    public BalanceGastosResponse ejecutar(
    		FiltroTipoPeriodo filtroPeriodo,
    		LocalDate fecha, 
    		LocalDate fechaDesde,
    		LocalDate fechaHasta
    		) {

    	Long usuarioId = usuarioAutenticado.obtenerId();
    	
    	// Se resuelve y valida el periodo
    	PeriodoDto periodo = resolverPeriodo.resolver(
    			filtroPeriodo,
    			fecha,
    			fechaDesde,
    			fechaHasta
    			);

    	GastoResumenDto resumenActivos = repository.obtenerResumenGasto(
    			usuarioId, 
    			periodo.fechaInicio(), 
    			periodo.fechaFin(),
    			EstadoMovimiento.ACTIVO
    			);
    	
    	GastoResumenDto resumenAnulados = repository.obtenerResumenGasto(
    			usuarioId, 
    			periodo.fechaInicio(), 
    			periodo.fechaFin(), 
    			EstadoMovimiento.ANULADO
    			);
    	
    	return new BalanceGastosResponse(
    			filtroPeriodo.name(),
    			periodo.fechaInicio(),
    			periodo.fechaFin(),
    			resumenActivos.cantidad(), 
    			resumenActivos.total(), 
    			resumenAnulados.cantidad(), 
    			resumenAnulados.total()
    			);
    }
}