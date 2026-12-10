package com.finanzas.app.balanceYEstadisticas.estadisticas.application;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;

@Component
public class NormalizarFecha {

	public LocalDateTime normalizar(
            LocalDateTime fecha,
            AgrupacionEvolucion agrupacion) {

        return switch (agrupacion) {

            case HORA -> fecha.withMinute(0)
                              .withSecond(0)
                              .withNano(0);

            case DIA -> fecha.toLocalDate().atStartOfDay();

            case MES -> fecha.withDayOfMonth(1)
                             .toLocalDate()
                             .atStartOfDay();
        };
    }
}
