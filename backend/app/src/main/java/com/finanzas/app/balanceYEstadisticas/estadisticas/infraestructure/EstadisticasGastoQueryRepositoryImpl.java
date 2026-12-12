package com.finanzas.app.balanceYEstadisticas.estadisticas.infraestructure;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoMovimientoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.gastos.categorias.application.contract.CategoriaGastoApplication;
import com.finanzas.app.gastos.gastos.application.contract.GastoApplication;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoTotalPorCategoriaData;
import com.finanzas.app.gastos.recurrentes.application.contract.ConfGastoRecurrenteApplication;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EstadisticasGastoQueryRepositoryImpl implements EstadisticasGastoQueryRepository {

    private final GastoApplication gastoApplication;
    private final CategoriaGastoApplication categoriaGastoApplication;
    private final ConfGastoRecurrenteApplication confGastoRecurrenteApplication;

	@Override
	public List<GastoTotalPorCategoriaDto> obtenerTotalPorCategoria(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
	) {
		
		List<GastoTotalPorCategoriaData> lista = gastoApplication.obtenerTotalesPorCategoria(
				usuarioId, 
				fechaInicio, 
				fechaFin
				);
		
		
		List<GastoTotalPorCategoriaDto> response = lista.stream()
				.map(categoria -> 
					new GastoTotalPorCategoriaDto(
						categoria.categoriaId().value(),
						categoriaGastoApplication.obtenerDatos(categoria.categoriaId().value(), usuarioId).nombre(),
						categoria.total().value()
						) 
				)
				.toList(); 
		
		return response;
	}
	
	// -------
	
	@Override
	public List<GastoMovimientoEvolucionDto> obtenerGastosMovimientoEvolucion(
			Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	    ) {
		
		List<GastoMovimientoEvolucionData> lista = gastoApplication.obtenerGastosMovimientoEvolucion(
				usuarioId,
			    fechaInicio,
			    fechaFin
			);
		
		return lista.stream()
				.map(gasto -> 
				new GastoMovimientoEvolucionDto(
						gasto.id(),
						gasto.descripcion().value(),
						gasto.fechaCreacion().value(),
						gasto.importe().value()
						)
				)
				.toList();
	}
	
	// -------

	@Override
	public List<GastoRecurrentePagoEvolucionDto> obtenerPagosRecurrentesEvolucion(
			Long usuarioId,
			LocalDateTime fechaInicio, 
			LocalDateTime fechaFin
	) {

		List<GastoRecurrentePagoEvolucionData> lista = gastoApplication.obtenerPagosRecurrentesEvolucion(
				usuarioId,
			    fechaInicio,
			    fechaFin
			);
		
		return lista.stream()
				.map(pago -> 
				new GastoRecurrentePagoEvolucionDto(
						pago.idConfiguracion(),
						confGastoRecurrenteApplication.obtenerDatos(pago.idConfiguracion(), usuarioId).descripcion().value(),
						pago.fechaPagoRecurrente().value(),
						pago.importe().value(),
						confGastoRecurrenteApplication.obtenerDatos(pago.idConfiguracion(), usuarioId).estado().name()
						)
				)
				.toList();
	}
}