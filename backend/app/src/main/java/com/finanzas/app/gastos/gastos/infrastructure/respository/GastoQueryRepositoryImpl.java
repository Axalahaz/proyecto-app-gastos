package com.finanzas.app.gastos.gastos.infrastructure.respository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finanzas.app.gastos.gastos.application.dto.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoTotalPorCategoriaData;
import com.finanzas.app.gastos.gastos.domain.GastoQueryRepository;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class GastoQueryRepositoryImpl implements GastoQueryRepository{
	
	private final GastoQueryRepositoryJPA jpaQueryRepository;
	
	@Override
	public List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
			Long usuarioId, 
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin
			) {
		
		return jpaQueryRepository.obtenerTotalesPorCategoria(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}

	@Override
	public List<GastoMovimientoEvolucionData> obtenerGastosMovimientoEvolucion(Long usuarioId,
			LocalDateTime fechaInicio, LocalDateTime fechaFin) {
		return jpaQueryRepository.obtenerGastosPorPeriodo(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}

	@Override
	public List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesEvolucion(Long usuarioId,
			LocalDateTime fechaInicio, LocalDateTime fechaFin) {
		return jpaQueryRepository.obtenerPagosRecurrentesPorPeriodo(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}
	
	
}
