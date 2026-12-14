package com.finanzas.app.gastos.recurrentes.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.gastos.recurrentes.application.contract.ConfGastoRecurrenteApplication;
import com.finanzas.app.gastos.recurrentes.application.dto.data.ConfGastoRecurrenteData;
import com.finanzas.app.gastos.recurrentes.application.service.write.EliminarTodosPorUsuarioConfGastoRecurrenteCommandService;
import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrente;
import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrenteRepository;
import com.finanzas.app.shared.domain.enums.Frecuencia;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConfGastoRecurrenteApplicationService implements ConfGastoRecurrenteApplication {

	private final ConfGastoRecurrenteApplicationQuery confGastoRecurrenteApplicationQuery;
    private final ConfGastoRecurrenteRepository repository;
    private final ConfGastoRecurrenteFactory confGastoRecurrenteFactory;
    
	private final EliminarTodosPorUsuarioConfGastoRecurrenteCommandService eliminarDatosDeUsuarioService;

    @Override
    @Transactional(readOnly = true)
    public boolean existePorDescripcion(
        String descripcion,
        Long confGastoRecurrenteId,
        Long usuarioId
    ) {
        return repository.existePorDescripcion(descripcion, confGastoRecurrenteId, usuarioId);
    }

    @Override
    @Transactional(readOnly = true)
    public Long crearDesdeGasto(
        Long usuarioId,
        String descripcion,
        Long categoriaGastoId,
        Frecuencia frecuencia,
        Integer diaVencimiento,
        Integer mesVencimiento
    ) {

    	ConfGastoRecurrente confGastoRecurrente = confGastoRecurrenteFactory.crear(
        		usuarioId,
        		descripcion,
        		categoriaGastoId,
     		    frecuencia,
     		    diaVencimiento,
    		   	mesVencimiento
        );
    	
    	ConfGastoRecurrente guardado = repository.guardar(confGastoRecurrente);
    	
        return guardado.getId();
    }
    
    @Override
    @Transactional(readOnly = true)
    public ConfGastoRecurrenteData obtenerDatos(
        Long confGastoRecurrenteId,
        Long usuarioId
    ) {

    	ConfGastoRecurrente confGastoRecurrente = confGastoRecurrenteApplicationQuery
        		.obtenerPorId(confGastoRecurrenteId, usuarioId);

        confGastoRecurrente.validarConfRecurrenciaEstaActiva();

        return new ConfGastoRecurrenteData(
            confGastoRecurrente.getId(),
            confGastoRecurrente.getUsuarioId().value(),
        	confGastoRecurrente.getDescripcion().value(),
            confGastoRecurrente.getCategoriaGastoId().value(),
            confGastoRecurrente.getPeriodicidad().frecuencia().name(),
            confGastoRecurrente.getPeriodicidad().diaVencimiento(),
            confGastoRecurrente.getPeriodicidad().mesVencimiento(),
            confGastoRecurrente.getEstado().name()
        );
    }
    
    @Override
	@Transactional
	public void eliminarDatosDeUsuario(Long usuarioId) {
		eliminarDatosDeUsuarioService.ejecutar(usuarioId);
	}
}