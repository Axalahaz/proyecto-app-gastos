package com.finanzas.app.gastos.gastos.infrastructure.respository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import com.finanzas.app.gastos.gastos.infrastructure.GastoEntityJPA;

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
			@Param("filtroEstadoMov") String filtroEstadoMov);
	
	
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
		    @Param("filtroEstadoMov") String filtroEstadoMov);
		
	
	// EVOLUCION DE GASTOS
	
	@Query(value = """
		    SELECT
		    	g.id, 
		        DATE_TRUNC(:agrupacion, g.fechaCreacion) AS fecha,
		        COALESCE(SUM(g.monto), 0) AS total
		    FROM GastoEntityJPA g
		    WHERE g.usuarioId = :usuarioId 
		    	AND g.estado = :filtroEstadoMov
		    	AND g.fechaCreacion >= :fechaInicio
		    	AND g.fechaCreacion < :fechaFin
		    GROUP BY DATE_TRUNC(:agrupacion, g.fechaCreacion)
		    ORDER BY fecha ASC
		    """, nativeQuery = true)
	List<Object[]> consultarEvolucionGastos(
		@Param("usuarioId") Long usuarioId,
	    @Param("fechaInicio") LocalDateTime fechaInicio,
	    @Param("fechaFin") LocalDateTime fechaFin,
	    @Param("agrupacion") String agrupacion,
	    @Param("filtroEstadoMov") String filtroEstadoMov);
	

	// ---------------------------------------------------------------
	// TOTAL PAGOS RECURRENTES POR FECHA
	
	@Query("""
			SELECT COUNT(g), COALESCE(SUM(g.monto), 0)
			FROM GastoEntityJPA g
			JOIN ConfGastoRecurrenteEntityJPA cgr
		        ON cgr.id = g.confGastoRecurrenteId
			WHERE g.usuarioId = :usuarioId  
				AND g.estado = :filtroEstadoMov
				AND g.confGastoRecurrenteId IS NOT NULL
				AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechafin
				AND cgr.estado IN :estadosRecurrente
			""")
	Object[] obtenerResumenPagos(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechafin") LocalDateTime fechafin,
			@Param("filtroEstadoMov") String filtroEstadoMov,
			@Param("estadosRecurrente") List<String> estadosRecurrente
			);
	
	// ---------------------------------------------------------------
	// DETALLE DE PAGOS RECURRENTES
	
	@Query("""
		    SELECT g.descripcion, g.monto, c.nombre, g.fechaCreacion
		    FROM GastoEntityJPA g
		    JOIN CategoriaGastoEntityJPA c
		        ON c.id = g.categoriaGastoId
		    JOIN ConfGastoRecurrenteEntityJPA cgr
		        ON gr.id = g.confGastoRecurrenteId
		    WHERE g.usuarioId = :usuarioId 
			    AND g.estado IN :estadosMovimiento
			    AND g.confGastoRecurrenteId IS NOT NULL
			    AND g.fechaCreacion >= :fechaInicio
				AND g.fechaCreacion < :fechafin
				AND cgr.estado IN :estadosRecurrente
			ORDER BY 
				g.fechaCreacion DESC
		""")
	List<Object[]> obtenerDetallePagosRealizados(
			@Param("usuarioId") Long usuarioId,
			@Param("fechaInicio") LocalDateTime fechaInicio,
			@Param("fechafin") LocalDateTime fechafin,
			@Param("estadosMovimiento") List<String> estadosMovimiento,
			@Param("estadosRecurrente") List<String> estadosRecurrente
			);
	

	
}
