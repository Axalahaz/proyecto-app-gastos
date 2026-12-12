package com.finanzas.app.gastos.gastos.domain;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.gastos.gastos.application.contract.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoTotalPorCategoriaData;

// READ MODEL

public interface GastoQueryRepository {
	
	// *******************************************************************
	// PARA USO DE BALANCE Y ESTADISTICAS
	// *******************************************************************

	// - Consideran al usuario
    
	// ---------------------------------------------------------------
	// TOTAL GASTOS POR CATEGORIA (activos)
	
    List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
			Long usuarioId, 
			LocalDateTime fechaInicio,
			LocalDateTime fechaFin
			);
    
    // ---------------------------------------------------------------
 	// LISTA GASTOS (activos)
 	
 	List<GastoMovimientoEvolucionData> obtenerGastosMovimientoEvolucion(
 			Long usuarioId,
 	        LocalDateTime fechaInicio,
 	        LocalDateTime fechaFin
 	        );

 	// ---------------------------------------------------------------
 	// LISTA PAGOS RECURRENTES (activos)
 	
 	List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesEvolucion(
 	        Long usuarioId,
 	        LocalDateTime fechaInicio,
 	        LocalDateTime fechaFin
 	    );
}   
