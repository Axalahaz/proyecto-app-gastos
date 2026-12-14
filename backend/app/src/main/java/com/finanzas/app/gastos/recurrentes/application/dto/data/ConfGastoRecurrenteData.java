package com.finanzas.app.gastos.recurrentes.application.dto.data;

public record ConfGastoRecurrenteData(
		
    Long id,
    Long usuarioId,
    String descripcion,
    Long categoriaGastoId,
    String frecuencia,
    Integer diaVencimiento,
    Integer mesVencimiento,
    String estado
) {}