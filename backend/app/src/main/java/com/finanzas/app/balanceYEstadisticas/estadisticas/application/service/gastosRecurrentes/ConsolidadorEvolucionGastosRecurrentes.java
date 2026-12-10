package com.finanzas.app.balanceYEstadisticas.estadisticas.application.service.gastosRecurrentes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.finanzas.app.balanceYEstadisticas.estadisticas.application.NormalizarFecha;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.AgrupacionEvolucion;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.GastoRecurrentePagoDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.PuntoEvolucionGastoRecurrenteDto;
import com.finanzas.app.balanceYEstadisticas.estadisticas.application.dto.gastosRecurrentes.SerieEvolucionGastoRecurrenteDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ConsolidadorEvolucionGastosRecurrentes {
	
    private final NormalizarFecha normalizarFecha;

    public List<SerieEvolucionGastoRecurrenteDto> consolidar(
            List<GastoRecurrentePagoDto> pagos,
            List<LocalDateTime> periodos,
            AgrupacionEvolucion agrupacion) {

        // Agrupar los pagos por configuración recurrente.
        Map<Long, List<GastoRecurrentePagoDto>> pagosPorConfiguracion =
                pagos.stream()
                    .collect(Collectors.groupingBy(
                        GastoRecurrentePagoDto::idConfiguracion,
                        LinkedHashMap::new,
                        Collectors.toList()
                    ));

        List<SerieEvolucionGastoRecurrenteDto> series =
                new ArrayList<>();

        // Construir una serie independiente para cada configuración.
        for (Map.Entry<Long, List<GastoRecurrentePagoDto>> entry
                : pagosPorConfiguracion.entrySet()) {

            Long idConfiguracion = entry.getKey();

            List<GastoRecurrentePagoDto> pagosConfiguracion =
                    entry.getValue();

            String nombre = pagosConfiguracion.get(0).descripcion();

            // Agrupar y sumar los pagos por período.
            Map<LocalDateTime, BigDecimal> totalesPorPeriodo =
                    new HashMap<>();

            for (GastoRecurrentePagoDto pago : pagosConfiguracion) {

                LocalDateTime fechaPeriodo =
                        normalizarFecha.normalizar(pago.fecha(), agrupacion);

                totalesPorPeriodo.merge(
                    fechaPeriodo,
                    pago.monto(),
                    BigDecimal::add
                );
            }

            // Completar todos los períodos, incluso los que no tienen pagos.
            List<PuntoEvolucionGastoRecurrenteDto> evolucion =
                    periodos.stream()
                        .map(fecha -> new PuntoEvolucionGastoRecurrenteDto(
                            fecha,
                            totalesPorPeriodo.getOrDefault(
                                fecha,
                                BigDecimal.ZERO
                            )
                        ))
                        .toList();

            series.add(new SerieEvolucionGastoRecurrenteDto(
                idConfiguracion,
                nombre,
                evolucion
            ));
        }

        return series;
    }
}