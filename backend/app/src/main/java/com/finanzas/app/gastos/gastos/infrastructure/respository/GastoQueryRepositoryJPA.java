package com.finanzas.app.gastos.gastos.infrastructure.respository;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.finanzas.app.gastos.gastos.application.contract.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoTotalPorCategoriaData;
import com.finanzas.app.gastos.gastos.infrastructure.GastoEntityJPA;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

// READ MODEL / REPORTING

@Repository
public interface GastoQueryRepositoryJPA extends JpaRepository<GastoEntityJPA, Long>{
	
	// ********************************
	// ------------ BALANCE -----------
	// ********************************
	
	// TOTAL GASTOS POR PERIODO
	
	@Query("""
			SELECT new com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto(
				COUNT(g), 
				COALESCE(SUM(g.importe), 0)
			)
			FROM GastoEntityJPA g
			WHERE g.usuarioId = :usuarioId
				AND g.estado = :filtroEstadoMov
				AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechafin
			""")
	GastoResumenDto obtenerResumenGasto(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechafin") LocalDateTime fechafin,
			@Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov);
	
	
	// ********************************
	// --------- ESTADISTICAS ---------
	// ********************************
	
	// TOTAL GASTOS POR CATEGORIA (listo)
	
	@Query("""
		SELECT new com.finanzas.app.gastos.gastos.application.dto.GastoTotalPorCategoriaData(
	        g.categoriaGastoId,
	        COALESCE(SUM(g.importe), 0)
	    )
	    FROM GastoEntityJPA g
	    WHERE g.usuarioId = :usuarioId
	        AND g.estado = :estado
	        AND g.fechaCreacion >= :fechaInicio
	        AND g.fechaCreacion < :fechaFin
	    GROUP BY g.categoriaGastoId
	    ORDER BY g.categoriaGastoId ASC
	    """)
	List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
		    @Param("fechafin") LocalDateTime fechafin,
		    @Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov);
		
	
	// LISTA GASTOS
	
	@Query("""
		SELECT new com.finanzas.app.gastos.gastos.application.dto.GastoMovimientoEvolucionData(
			    g.id, 
			    g.descripcion, 
			    g.fechaCreacion, 
			    g.importe
		    )
		    FROM GastoEntityJPA g
		    WHERE g.usuarioId = :usuarioId 
		    	AND g.estado = :filtroEstadoMov
		    	AND g.fechaCreacion >= :fechaInicio
		    	AND g.fechaCreacion < :fechaFin
		    ORDER BY g.fechaCreacion ASC
		    """)
	List<GastoMovimientoEvolucionData> obtenerGastosPorPeriodo(
		@Param("usuarioId") Long usuarioId,
	    @Param("fechaInicio") LocalDateTime fechaInicio,
	    @Param("fechaFin") LocalDateTime fechaFin,
	    @Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov
	    );
	

	// ---------------------------------------------------------------
	// LISTA GASTOS PAGOS RECURRENTES
	
	@Query("""
		SELECT new com.finanzas.app.gastos.gastos.application.dto.GastoRecurrentePagoEvolucionData(
				g.id,
			    g.confGastoRecurrenteId,
	            g.fechaPagoRecurrente,
	            g.importe,
	        )
			FROM GastoEntityJPA g
			WHERE g.usuarioId = :usuarioId 
				AND g.confGastoRecurrenteId IS NOT NULL
				AND g.estado = :filtroEstadoMov
				AND g.fechaPagoRecurrente >= :fechaInicio
				AND g.fechaPagoRecurrente < :fechaFin
			ORDER BY g.fechaPagoRecurrente ASC
			""")
	List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesPorPeriodo(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechaFin") LocalDateTime fechaFin,
			@Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov
			);
	
}
