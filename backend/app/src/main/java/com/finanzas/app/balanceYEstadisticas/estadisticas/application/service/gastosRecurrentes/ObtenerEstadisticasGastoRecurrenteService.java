package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastosRecurrentes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.BalanceGastosRecurrentesResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrenteResumenDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentesPagosDto;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroEstadoMovimiento;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroEstadoRecurrente;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroFrecuenciaGastoRecurrente;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;
import com.finanzas.app.shared.exception.exceptionImpl.ValidationException;

import lombok.RequiredArgsConstructor;


@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEstadisticasGastoRecurrenteService {

    private final BalanceGastoQueryRepository repository;

    public BalanceGastosRecurrentesResponse ejecutar(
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
        
        GastoRecurrenteResumenDto resumenActivos = repository.obtenerResumenGasto(fechaInicio, fechaFin, EstadoMovimiento.ACTIVO);
        GastoRecurrenteResumenDto resumenAnulados = repository.obtenerResumenGasto(fechaInicio, fechaFin, EstadoMovimiento.ANULADO);

        List<GastoRecurrentesPagosDto> porPagos =
                repository.obtenerDetallePagosRealizados(fechaInicio, fechaFin, EstadoMovimiento.ACTIVO);

        return BalanceGastosRecurrentesResponse.of(total, porPagos);
    }
}