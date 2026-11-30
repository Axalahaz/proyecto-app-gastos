package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.BalanceGastosResponse;
import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

import lombok.RequiredArgsConstructor;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEstadisticasGastosPorCategoriaService {

    private final BalanceGastoQueryRepository repository;

    public BalanceGastosResponse ejecutar(
    		FiltroTipoPeriodo filtroFecha,
    		LocalDate fecha, 
    		LocalDate fechaDesde,
    		LocalDate fechaHasta
    		) {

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
        
        List<GastoTotalPorCategoriaDto> porCategoria =
                repository.obtenerTotalPorCategoria(userId, fechaInicio, fechaFin, estados);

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