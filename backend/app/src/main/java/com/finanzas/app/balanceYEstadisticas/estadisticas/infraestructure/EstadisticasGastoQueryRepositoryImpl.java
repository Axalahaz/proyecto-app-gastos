package com.finanzas.app.balanceYEstadisticas.estadisticas.infraestructure;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrenteResumenDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentesPagosDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.dto.GastoEvolucionDto;
import com.finanzas.app.gastos.gastos.infrastructure.respository.GastoQueryRepositoryJPA;
import com.finanzas.app.gastos.recurrentes.domain.EstadoConf;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EstadisticasGastoQueryRepositoryImpl implements EstadisticasGastoQueryRepository {

    private final GastoQueryRepositoryJPA gastoJPA;

	@Override
	public List<GastoTotalPorCategoriaDto> obtenerTotalPorCategoria(
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
	) {
		
		List<Object[]> lista = gastoJPA.obtenerTotalesPorCategoria(
				fechaInicio, fechaFin, EstadoMovimiento.ACTIVO.name());
	    
		return lista.stream()
	            .map(obj -> new GastoTotalPorCategoriaDto(
	            		(Long) obj[0],
	                    (String) obj[1],
	                    (BigDecimal) obj[2]
	            ))
	            .toList();
	}
	
	// -------
	
	@Override
	public List<GastoEvolucionDto> obtenerEvolucionGastos(
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin,
	        AgrupacionEvolucion agrupacion
	    ) {
		
		List<Object[]> filas = gastoJPA.consultarEvolucionGastos(
			    fechaInicio,
			    fechaFin,
			    agrupacion.getUnidadPostgres(),
			    EstadoMovimiento.ACTIVO.name()
			);
		
		return filas.stream()
		        .map(obj -> new GastoEvolucionDto(
		        		(Long) obj[0],
		        		((Timestamp) obj[1]).toLocalDateTime(),
		                (BigDecimal) obj[2]
		        ))
		        .toList();
	}
	
	// -------

	@Override
	public GastoRecurrenteResumenDto obtenerResumenPagos(
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin,
			EstadoMovimiento filtroEstadoMov
	) {
		Object[] resultado = gastoJPA.obtenerResumenPagos(fechaInicio, fechaFin, filtroEstadoMov);
		
		return GastoRecurrenteResumenDto.crear(
                (Long) resultado[0],
                (BigDecimal) resultado[1]
        );
	}

	@Override
	public List<GastoRecurrentesPagosDto> obtenerDetallePagosRealizados(
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin, 
			List<EstadoMovimiento> estados, 
			List<EstadoConf> recurrente
	) {
		return gastoJPA.obtenerDetallePagosRealizados(fechaInicio, fechaFin, estados, recurrente)
	            .stream()
	            .map(obj -> GastoRecurrentesPagosDto.of(
	                    (String) obj[0],
	                    (BigDecimal) obj[1],
	                    (String) obj[2],
	                    (LocalDateTime) obj[3]
	            ))
	            .toList();
	}

}