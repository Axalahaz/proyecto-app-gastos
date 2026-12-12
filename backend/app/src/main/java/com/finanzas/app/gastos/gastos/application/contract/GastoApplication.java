package com.finanzas.app.gastos.gastos.application.contract;

import java.time.LocalDateTime;
import java.util.List;

import com.finanzas.app.gastos.gastos.application.contract.data.GastoData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoMovimientoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoRecurrentePagoEvolucionData;
import com.finanzas.app.gastos.gastos.application.contract.data.GastoTotalPorCategoriaData;

/**
 * Define el contrato público de comunicación del componente
 * recurrentes con otros componentes de la aplicación.
 */
public interface GastoApplication {
	
	// Comunicacion para indicar si se creo a partir de una configuracion recurrente
	boolean existePorConfGastoRecurrenteId(
		Long confGastoRecurrenteId,
		Long usuarioId
	);

	// Comunicacion para obtener datos necesarios para registro
	GastoData obtenerDatos(
	    Long gastoId,
	    Long usuarioId
	);
	
	// Comunicacion al eliminar datos asociados al usuario
    void eliminarDatosDeUsuario(Long usuarioId);
    
    // *************************************
    // PARA BALANCE Y ESTADISTICA
    // *************************************

 	// Comunicacion para obtener totales por categoria segun periodo
 	List<GastoTotalPorCategoriaData> obtenerTotalesPorCategoria(
 		Long usuarioId,
 	    LocalDateTime fechaInicio,
 	    LocalDateTime fechaFin
 	);

 	// Comunicacion para obtener la evolucion de datos segun periodo
 	
 	List<GastoMovimientoEvolucionData> obtenerGastosMovimientoEvolucion(
			Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	        );
 	
 	List<GastoRecurrentePagoEvolucionData> obtenerPagosRecurrentesEvolucion(
	        Long usuarioId,
	        LocalDateTime fechaInicio,
	        LocalDateTime fechaFin
	    );
}