package com.finanzas.app.gastos.recurrentes.application.service.write;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.gastos.categorias.application.contract.CategoriaGastoApplication;
import com.finanzas.app.gastos.recurrentes.application.ConfGastoRecurrenteApplicationMapper;
import com.finanzas.app.gastos.recurrentes.application.ConfGastoRecurrenteApplicationQuery;
import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrente;
import com.finanzas.app.gastos.recurrentes.domain.ConfGastoRecurrenteRepository;
import com.finanzas.app.gastos.recurrentes.presentation.dto.ConfGastoRecurrenteResponse;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;
import com.finanzas.app.shared.domain.vo.CategoriaId;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;

import lombok.RequiredArgsConstructor;

@Transactional
@Service
@RequiredArgsConstructor
public class EditarConfGastoRecurrenteBasicoCommandService {

	private final CategoriaGastoApplication categoriaGastoApplication;

	private final ConfGastoRecurrenteApplicationQuery confGastoRecurrenteApplicationQuery;
    private final ConfGastoRecurrenteRepository gastoRecurrenteRepository;
    private final ConfGastoRecurrenteApplicationMapper mapperConf;
    
    private final UsuarioAutenticado usuarioAutenticado;
    
    public ConfGastoRecurrenteResponse ejecutar(
            Long gastoRecurrenteId,
            String descripcion,
            Long nuevaCategoriaId
    		) {

    	Long usuarioId = usuarioAutenticado.obtenerId();
    	
    	ConfGastoRecurrente confGastoRecurrente = confGastoRecurrenteApplicationQuery
    			.obtenerPorId(gastoRecurrenteId, usuarioId);
    	
    	Descripcion descripcionVO = descripcion != null
    			? new Descripcion(descripcion)
    			: null;
    	
        // --------------------------
    	// comprobar que exista categoria
    	CategoriaId categoriaIdVO = null;
        if (nuevaCategoriaId != null) {
            categoriaGastoApplication.existePorId(nuevaCategoriaId, usuarioId);
            categoriaIdVO = new CategoriaId(nuevaCategoriaId);
        }

        // --------------------------
        // Verifica la existencia de duplicados  
        if (descripcionVO != null) {
        	confGastoRecurrenteApplicationQuery.existePorDescripcion(descripcionVO.value(), confGastoRecurrente.getId(), usuarioId);
        }
        
        confGastoRecurrente.editarDescripcion(
        		categoriaIdVO,
        		descripcionVO,
        		new Fecha(LocalDateTime.now())
        		);
 
        ConfGastoRecurrente actualizado = gastoRecurrenteRepository.guardar(confGastoRecurrente);

        return mapperConf.mapToResponse(actualizado);
    }
}