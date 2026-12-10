package com.finanzas.app.gastos.gastos.infrastructure.respository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import com.finanzas.app.gastos.gastos.infrastructure.GastoEntityJPA;
import com.finanzas.app.gastos.recurrentes.domain.EstadoConf;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

// READ MODEL / REPORTING

//@Repository
@NoRepositoryBean
public interface GastoQueryRepositoryJPA extends JpaRepository<GastoEntityJPA, Long>{
	
	// ********************************
	// ------------ BALANCE -----------
	// ********************************
	
	// TOTAL GASTOS POR PERIODO
	
	@Query("""
			SELECT COUNT(g), COALESCE(SUM(g.monto), 0)
			FROM GastoEntityJPA g
			WHERE g.usuarioId = :usuarioId
				AND g.estado = :filtroEstadoMov
				AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechafin
			""")
	Object[] obtenerResumenGasto(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechafin") LocalDateTime fechafin,
			@Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov);
	
	
	// ********************************
	// --------- ESTADISTICAS ---------
	// ********************************
	
	// TOTAL GASTOS POR CATEGORIA
	
	@Query("""
		    SELECT c.id, c.nombre, COALESCE(SUM(g.monto), 0)
		    FROM GastoEntityJPA g
		    JOIN CategoriaGastoEntityJPA c
		        ON c.id = g.categoriaGastoId
		    WHERE g.usuarioId = :usuarioId 
			    AND g.estado = :filtroEstadoMov
			    AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechafin
			GROUP BY c.id, c.nombre
			ORDER BY c.nombre ASC
		""")
	List<Object[]> obtenerTotalesPorCategoria(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
		    @Param("fechafin") LocalDateTime fechafin,
		    @Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov);
		
	
	// LISTA GASTOS
	
	@Query("""
		    SELECT g.id, g.descripcion, g.fechaCreacion, g.monto
		    FROM GastoEntityJPA g
		    WHERE g.usuarioId = :usuarioId 
		    	AND g.estado = :filtroEstadoMov
		    	AND g.fechaCreacion >= :fechaInicio
		    	AND g.fechaCreacion < :fechaFin
		    ORDER BY g.fechaCreacion ASC
		    """)
	List<Object[]> obtenerGastosPorPeriodo(
		@Param("usuarioId") Long usuarioId,
	    @Param("fechaInicio") LocalDateTime fechaInicio,
	    @Param("fechaFin") LocalDateTime fechaFin,
	    @Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov
	    );
	

	// ---------------------------------------------------------------
	// LISTA GASTOS PAGOS RECURRENTES
	
	@Query("""
			SELECT
			    g.confGastoRecurrente.id,
	            cgr.descripcion,
	            g.fechaCreacion,
	            g.monto
			FROM GastoEntityJPA g
			INNER JOIN ConfGastoRecurrenteEntityJPA cgr
			    ON cgr.id = g.confGastoRecurrenteId
			WHERE g.usuarioId = :usuarioId 
				AND cgr.usuarioId = :usuarioId 
				AND g.confGastoRecurrenteId IS NOT NULL
				AND g.estado = :filtroEstadoMov
				AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechaFin
				AND cgr.estado = :estadoRecurrente
			ORDER BY fecha ASC;
			""")
	List<Object[]> obtenerEvolucionGastosRecurrentes(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechafin") LocalDateTime fechafin,
			@Param("filtroEstadoMov") EstadoMovimiento filtroEstadoMov,
			@Param("estadoRecurrente") EstadoConf estadoRecurrente
			);
	
}
