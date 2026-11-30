package com.finanzas.app.balanceYEstadisticas.balance.presentation;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.BalanceGastosResponse;
import com.finanzas.app.balanceYEstadisticas.balance.application.service.ObtenerBalanceGastoService;
import com.finanzas.app.balanceYEstadisticas.shared.FiltroTipoPeriodo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping("/api/balance")
public class BalanceController {

	private final ObtenerBalanceGastoService balanceGastoService;
	
    // ----------------------------------------------------
    // OBTENER BALANCE GASTOS (**futuro agregar ingresos)
    
	 @GetMapping("/gastos")
	 public ResponseEntity<BalanceGastosResponse> obtenerBalanceGasto(
	 		@RequestParam(defaultValue = "MENSUAL") FiltroTipoPeriodo tipoPeriodo,
	        @RequestParam(required = false) LocalDate fecha,
	        @RequestParam(required = false) LocalDate fechaDesde,
	        @RequestParam(required = false) LocalDate fechaHasta
	 		) {
		 BalanceGastosResponse balance = balanceGastoService.ejecutar(
				 tipoPeriodo, fecha, fechaDesde, fechaHasta
				 );
		 
		 return ResponseEntity.ok(balance);
	 }
}
