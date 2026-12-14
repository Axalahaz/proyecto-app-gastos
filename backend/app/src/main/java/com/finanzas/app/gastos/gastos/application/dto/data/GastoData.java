package com.finanzas.app.gastos.gastos.application.dto.data;

public record GastoData(
		
    Long id,
    Long usuarioId,
    String descripcion,
    Long categoriaGastoId,
    Long confGastoRecurrenteId
    
) {}