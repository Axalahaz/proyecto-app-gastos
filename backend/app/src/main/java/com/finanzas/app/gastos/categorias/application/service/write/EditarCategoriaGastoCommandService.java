package com.finanzas.app.gastos.categorias.application.service.write;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.gastos.categorias.application.CategoriaGastoApplicationQuery;
import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;
import com.finanzas.app.gastos.categorias.domain.CategoriaGastoRepository;
import com.finanzas.app.gastos.categorias.application.dto.CategoriaGastoResponse;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;
import com.finanzas.app.shared.domain.vo.Descripcion;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Transactional
@Service
@RequiredArgsConstructor
public class EditarCategoriaGastoCommandService {

	private final CategoriaGastoApplicationQuery categoriaQuery;

    private final CategoriaGastoRepository categoriaRepository;
    
    private final UsuarioAutenticado usuarioAutenticado;

    public CategoriaGastoResponse ejecutar(
    		Long categoriaId,
    		String descripcion
    		) {
    	
    	Long usuarioId = usuarioAutenticado.obtenerId();

    	CategoriaGasto categoria = categoriaQuery.obtenerPorId(categoriaId, usuarioId);
    	
    	categoria.validarEsTipoUsuario();
    	
    	Descripcion descripcionTrim = new Descripcion(descripcion.trim());
    	
    	categoria.actualizarDescripcion(descripcionTrim);
    	
    	CategoriaGasto guardada = categoriaRepository.guardar(categoria);
        
        log.info("Categoria Gasto editado correctamente");
        
        return CategoriaGastoResponse.from(guardada);
    }
}