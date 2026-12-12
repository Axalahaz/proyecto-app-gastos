package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastosRecurrentes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.GeneradorPeriodosCalendarioCompleto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.PeriodoDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.EvolucionGastosRecurrentesResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoEvolucionDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.SerieEvolucionGastoRecurrenteDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.domain.EstadisticasGastoQueryRepository;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;
import com.finanzas.app.balanceYEstadisticas.shared.ResolverPeriodo;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;

import lombok.RequiredArgsConstructor;


@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ObtenerEvolucionGastosRecurrentesService  {

    private final EstadisticasGastoQueryRepository repository;
    
    private final ResolverPeriodo resolverPeriodo;
    private final GeneradorPeriodosCalendarioCompleto generadorPeriodosCalendarioCompleto;
    private final ConsolidadorEvolucionGastosRecurrentes consolidador;
    
    private final UsuarioAutenticado usuarioAutenticado;

    public EvolucionGastosRecurrentesResponse ejecutar(
    		FiltroTipoPeriodo filtroFecha,
    		LocalDate fecha, 
    		LocalDate fechaDesde,
    		LocalDate fechaHasta
    		) {
    	
    	Long usuarioId = usuarioAutenticado.obtenerId();

    	// Resolver el período y su agrupación.
        PeriodoDto periodo = resolverPeriodo.resolver(
	        	filtroFecha,
	            fecha,
	            fechaDesde,
	            fechaHasta
	        );
    
	 	// Recuperar los pagos recurrentes del período.
	    List<GastoRecurrentePagoEvolucionDto> listaPagos =
	        repository.obtenerPagosRecurrentesEvolucion(
	            usuarioId,
	            periodo.fechaInicio(),
	            periodo.fechaFin()
        );
	    
	    // Generar todos los períodos esperados.
        List<LocalDateTime> periodos = generadorPeriodosCalendarioCompleto.generar(
            periodo.fechaInicio(),
            periodo.fechaFin(),
            periodo.agrupacion()
        );

        // Consolidar los pagos en series por configuración.
        List<SerieEvolucionGastoRecurrenteDto> evolucion =
            consolidador.consolidar(
                listaPagos,
                periodos,
                periodo.agrupacion()
            );

        return new EvolucionGastosRecurrentesResponse(
        	filtroFecha.name(),
            periodo.fechaInicio(),
            periodo.fechaFin(),
            evolucion
        );
    }
 }
