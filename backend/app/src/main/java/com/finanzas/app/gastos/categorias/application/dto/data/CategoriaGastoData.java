package com.finanzas.app.gastos.categorias.application.dto.data;

public record CategoriaGastoData(
    Long id,
    Long usuarioId,
    String nombre
) {}