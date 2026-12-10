package com.finanzas.app.balanceYEstadisticas.estadisticas.infraestructure;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoMovimientoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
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
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
	) {
		
		List<Object[]> lista = gastoJPA.obtenerTotalesPorCategoria(
				usuarioId, fechaInicio, fechaFin, EstadoMovimiento.ACTIVO);
	    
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
	public List<GastoMovimientoEvolucionDto> obtenerGastosMovimientoEvolucion(
			Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	    ) {
		
		List<Object[]> filas = gastoJPA.obtenerGastosPorPeriodo(
				usuarioId,
			    fechaInicio,
			    fechaFin,
			    EstadoMovimiento.ACTIVO
			);
		
		return filas.stream()
		        .map(obj -> new GastoMovimientoEvolucionDto(
		        		(Long) obj[0],
		        		(String) obj[01],
		        		((Timestamp) obj[2]).toLocalDateTime(),
		                (BigDecimal) obj[3]
		        ))
		        .toList();
	}
	
	// -------

	@Override
	public List<GastoRecurrentePagoDto> obtenerPagosRecurrentes(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
	) {
		List<Object[]> resultados = gastoJPA.obtenerEvolucionGastosRecurrentes(
		        usuarioId,
		        fechaInicio,
		        fechaFin,
		        EstadoMovimiento.ACTIVO,
		        EstadoConf.ACTIVA
		    );

		    return resultados.stream()
		        .map(resultado -> new GastoRecurrentePagoDto(
		            ((Number) resultado[0]).longValue(),
		            (String) resultado[1],
		            ((Timestamp) resultado[2]).toLocalDateTime(),
		            (BigDecimal) resultado[3]
		        ))
		        .toList();
	}
}