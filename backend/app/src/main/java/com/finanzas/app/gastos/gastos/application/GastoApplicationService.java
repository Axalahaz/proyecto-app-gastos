package com.finanzas.app.gastos.gastos.application;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.gastos.gastos.application.contract.GastoApplication;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoData;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoTotalPorCategoriaData;
import com.finanzas.app.gastos.gastos.application.service.write.EliminarTodosPorUsuarioGastoCommandService;
import com.finanzas.app.gastos.gastos.domain.Gasto;
import com.finanzas.app.gastos.gastos.domain.GastoQueryRepository;
import com.finanzas.app.gastos.gastos.domain.GastoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GastoApplicationService implements GastoApplication {

	private final GastoApplicationQuery gastoApplicationQuery;
	private final GastoRepository gastoRepository;
	private final GastoQueryRepository gastoQueryRepository;

	private final EliminarTodosPorUsuarioGastoCommandService eliminarDatosDeUsuarioService;
	
	@Transactional(readOnly  = true)
	@Override
	public boolean existePorConfGastoRecurrenteId(
			Long confGastoRecurrenteId, 
			Long usuarioId
			) {
		return gastoRepository.existePorConfGastoRecurrenteId(confGastoRecurrenteId, usuarioId);
	}

	@Transactional(readOnly  = true)
	@Override
	public GastoData obtenerDatos(
			Long gastoId, 
			Long usuarioId
			) {
		Gasto gasto = gastoApplicationQuery.obtenerPorId(gastoId, usuarioId);
		
		return new GastoData(
				gasto.getId().longValue(),
				gasto.getUsuarioId().value(),
				gasto.getDescripcion().value(),
				gasto.getCategoriaGastoId().value(),
				gasto.getConfGastoRecurrenteId()
				);
	}
	
	@Override
	@Transactional
	public void eliminarDatosDeUsuario(
			Long usuarioId
			) {
		eliminarDatosDeUsuarioService.ejecutar(usuarioId);
	}

	// ---------------------------------------
	
	@Transactional(readOnly  = true)
	@Override
	public List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
			Long usuarioId, 
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin
			) {
		return gastoQueryRepository.obtenerTotalesPorCategoria(
				usuarioId, fechaInicio, fechaFin);
	}

	@Override
	public List<GastoMovimientoEvolucionData> obtenerGastosMovimientoEvolucion(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
			) {
		return gastoQueryRepository.obtenerGastosMovimientoEvolucion(
				usuarioId, fechaInicio, fechaFin);
	}

	@Override
	public List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesEvolucion(
			Long usuarioId, 
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin
			) {
		return gastoQueryRepository.obtenerPagosRecurrentesEvolucion(
				usuarioId, fechaInicio, fechaFin);
	}
}