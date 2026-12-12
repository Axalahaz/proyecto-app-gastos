package com.finanzas.app.gastos.gastos.infrastructure.respository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finanzas.app.gastos.gastos.application.contract.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoTotalPorCategoriaData;
import com.finanzas.app.gastos.gastos.domain.GastoQueryRepository;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class GastoQueryRepositoryImpl implements GastoQueryRepository{
	
	private final GastoQueryRepositoryJPA jpaRepository;
	
	@Override
	public List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
			Long usuarioId, 
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin
			) {
		
		return jpaRepository.obtenerTotalesPorCategoria(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}

	@Override
	public List<GastoMovimientoEvolucionData> obtenerGastosMovimientoEvolucion(Long usuarioId,
			LocalDateTime fechaInicio, LocalDateTime fechaFin) {
		return jpaRepository.obtenerGastosPorPeriodo(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}

	@Override
	public List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesEvolucion(Long usuarioId,
			LocalDateTime fechaInicio, LocalDateTime fechaFin) {
		return jpaRepository.obtenerPagosRecurrentesPorPeriodo(
				usuarioId, 
				fechaInicio, 
				fechaFin, 
				EstadoMovimiento.ACTIVO
				);
	}
	
	
}
