package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.ResolverPeriodo;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.PeriodoDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.EstadisticasGastosResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoTotalPorCategoriaDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;

import lombok.RequiredArgsConstructor;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEstadisticasGastosPorCategoriaService {

    private final EstadisticasGastoQueryRepository repository;

    private final ResolverPeriodo resolverPeriodo;
    
    private final UsuarioAutenticado usuarioAutenticado;
    
    public EstadisticasGastosResponse ejecutar(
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
    	
        // se toman solo activos
        List<GastoTotalPorCategoriaDto> porCategoria =
                repository.obtenerTotalPorCategoria(usuarioId, periodo.fechaInicio(), periodo.fechaFin());

        return new EstadisticasGastosResponse(
        		filtroPeriodo.name(),
        		periodo.fechaInicio(),
        		periodo.fechaFin(),
        		porCategoria
        		);
    }
}