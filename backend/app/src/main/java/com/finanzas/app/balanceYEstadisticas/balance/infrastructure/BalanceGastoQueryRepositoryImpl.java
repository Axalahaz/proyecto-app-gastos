package com.finanzas.app.balanceYEstadisticas.balance.infrastructure;

import java.time.LocalDateTime;

import org.springframework.stereotype.Repository;

import com.finanzas.app.balanceYEstadisticas.balance.application.dto.gasto.GastoResumenDto;
import com.finanzas.app.balanceYEstadisticas.balance.domain.BalanceGastoQueryRepository;
import com.finanzas.app.gastos.gastos.application.dto.data.GastoResumenData;
import com.finanzas.app.gastos.gastos.infrastructure.respository.GastoQueryRepositoryJPA;
import com.finanzas.app.shared.domain.enums.EstadoMovimiento;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class BalanceGastoQueryRepositoryImpl implements BalanceGastoQueryRepository {

    private final GastoQueryRepositoryJPA gastoJPA;

    @Override
    public GastoResumenDto obtenerResumenGasto(
    		Long usuarioId, 
    		LocalDateTime fechaInicio, 
    		LocalDateTime fechaFin, 
    		EstadoMovimiento filtroEstadoMov
    		) {
    	
    	GastoResumenData resultado = gastoJPA.obtenerResumenGasto(
    		    usuarioId, fechaInicio, fechaFin, filtroEstadoMov
        		);
    	
        return new GastoResumenDto(
        		resultado.cantidad(),
        		resultado.total()
        		);
    }
}