package com.finanzas.app.balanceYEstadisticas.estadisticas.presentation;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.EvolucionFinancieraResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastos.EstadisticasGastosResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.EvolucionGastosRecurrentesResponse;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos.ObtenerEvolucionFinancieraService;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastosRecurrentes.ObtenerEvolucionGastosRecurrentesService;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastos.ObtenerEstadisticasGastosPorCategoriaService;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticasController {

	private final ObtenerEvolucionFinancieraService obtenerEvolucionFinanciera;
	private final ObtenerEstadisticasGastosPorCategoriaService obtenerGastosPorCategoriaService;
	private final ObtenerEvolucionGastosRecurrentesService obtenerGastoRecurrenteService; // ver si sirve!
	
	// ----------------------------------------------------
    // OBTENER DISTRIBUCION GASTOS POR CATEGORIA, solo activos (**futuro agregar ingresos)
    
	 @GetMapping("/gastos-por-categoria")
	 public ResponseEntity<EstadisticasGastosResponse> ObtenerEstadisticasGastosPorCategoria(
	 		@RequestParam(defaultValue = "MENSUAL") FiltroTipoPeriodo filtroPeriodo,
	        @RequestParam(required = false) LocalDate fecha,
	        @RequestParam(required = false) LocalDate fechaDesde,
	        @RequestParam(required = false) LocalDate fechaHasta
	 		) {
		 EstadisticasGastosResponse resultado = obtenerGastosPorCategoriaService.ejecutar(
				 filtroPeriodo, fecha, fechaDesde, fechaHasta
				 );
		 
		 return ResponseEntity.ok(resultado);
	 }

	 // ----------------------------------------------------
	 // OBTENER EVOLUCION FINANCIERA, solo activos (**futuro agregar ingresos)
	 
	 @GetMapping("/evolucion-gastos")
	 public ResponseEntity<EvolucionFinancieraResponse> ObtenerEvolucionFinancieraService(
			 @RequestParam(defaultValue = "MENSUAL") FiltroTipoPeriodo filtroPeriodo,
			 @RequestParam(required = false) LocalDate fecha,
			 @RequestParam(required = false) LocalDate fechaDesde,
			 @RequestParam(required = false) LocalDate fechaHasta
			 ) {
		 EvolucionFinancieraResponse resultado = obtenerEvolucionFinanciera.ejecutar(
				 filtroPeriodo, fecha, fechaDesde, fechaHasta
				 );
		 
		 return ResponseEntity.ok(resultado);
	 }
	
	 // ----------------------------------------------------
	 // OBTENER EVOLUCION GASTOS ASOCIADOS A CONFIGURACION GASTO RECURRENTE
	 
	 @GetMapping("/evolucion-gastos-recurrentes")
	 public ResponseEntity<EvolucionGastosRecurrentesResponse> obtenerEstadisticasGastoRecurrente(
			 @RequestParam(defaultValue = "MENSUAL") FiltroTipoPeriodo filtroPeriodo,
			 @RequestParam(required = false) LocalDate fecha,
		        @RequestParam(required = false) LocalDate fechaDesde,
		        @RequestParam(required = false) LocalDate fechaHasta
			 ) {
		 EvolucionGastosRecurrentesResponse resultado = obtenerGastoRecurrenteService.ejecutar(
				 filtroPeriodo, fecha, fechaDesde, fechaHasta
				 );
		 
		 return ResponseEntity.ok(resultado);
	 }
}
