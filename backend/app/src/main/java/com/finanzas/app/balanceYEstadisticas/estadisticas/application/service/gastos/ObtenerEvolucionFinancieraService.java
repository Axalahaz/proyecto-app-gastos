package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.GeneradorPeriodosCalendarioCompleto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.NormalizarFecha;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.ResolverPeriodo;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.EvolucionFinancieraDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.EvolucionFinancieraResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.PeriodoDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.GastoMovimientoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;

import lombok.RequiredArgsConstructor;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEvolucionFinancieraService {

    private final EstadisticasGastoQueryRepository repository;
    
    private final ResolverPeriodo resolverPeriodo;
    private final GeneradorPeriodosCalendarioCompleto generadorPeriodosCalendarioCompleto;
    private final NormalizarFecha normalizarFecha;
    
    private final UsuarioAutenticado usuarioAutenticado;

    public EvolucionFinancieraResponse ejecutar(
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
        List<GastoMovimientoEvolucionDto> listaGastos =
                repository.obtenerGastosMovimientoEvolucion(
                		usuarioId, 
                		periodo.fechaInicio(), 
                		periodo.fechaFin()
                		);
       
        // Se completa fechas faltantes del periodo
        List<LocalDateTime> periodos = generadorPeriodosCalendarioCompleto.generar(
        		periodo.fechaInicio(), 
        		periodo.fechaFin(), 
        		periodo.agrupacion()
        		);
        
        List<EvolucionFinancieraDto> listaCompleta = completarEvolucion(
        		periodos, 
        		listaGastos, 
        		periodo.agrupacion()
        		);
        
        return new EvolucionFinancieraResponse(
        		filtroPeriodo.name(),
        		periodo.fechaInicio(),
        		periodo.fechaFin(),
        		listaCompleta
        );
    }
    
    // ------------------------------------------------------------------------
    private List<EvolucionFinancieraDto> completarEvolucion(
            List<LocalDateTime> periodos,
            List<GastoMovimientoEvolucionDto> gastos,
            AgrupacionEvolucion agrupacion
            ) {

        Map<LocalDateTime, BigDecimal> gastosPorPeriodo = gastos.stream()
            .collect(Collectors.groupingBy(
                gasto -> normalizarFecha.normalizar(gasto.fechaCreacion(), agrupacion),
                Collectors.reducing(
                    BigDecimal.ZERO,
                    GastoMovimientoEvolucionDto::monto,
                    BigDecimal::add
                )
            ));

        return periodos.stream()
            .map(fecha -> new EvolucionFinancieraDto(
                fecha,
                BigDecimal.ZERO,
                gastosPorPeriodo.getOrDefault(fecha, BigDecimal.ZERO)
            ))
            .toList();
    }
    
}