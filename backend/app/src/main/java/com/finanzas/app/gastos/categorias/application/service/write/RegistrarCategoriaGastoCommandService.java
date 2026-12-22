package com.finanzas.app.gastos.categorias.application.service.write;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finanzas.app.gastos.categorias.application.dto.CategoriaGastoResponse;
import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;
import com.finanzas.app.gastos.categorias.domain.CategoriaGastoRepository;
import com.finanzas.app.shared.application.security.UsuarioAutenticado;
import com.finanzas.app.shared.domain.enums.Origen;
import com.finanzas.app.shared.domain.vo.Descripcion;
import com.finanzas.app.shared.domain.vo.Fecha;
import com.finanzas.app.shared.domain.vo.UsuarioId;
import com.finanzas.app.shared.exception.exceptionImpl.ConflictException;

import lombok.RequiredArgsConstructor;

@Transactional
@Service
@RequiredArgsConstructor
public class RegistrarCategoriaGastoCommandService {

	private final CategoriaGastoRepository categoriaRepository;

    private final UsuarioAutenticado usuarioAutenticado;
    
    public CategoriaGastoResponse ejecutar(
    		String descripcion,
    		boolean favorita
    		) {
    	
    	Long usuarioId = usuarioAutenticado.obtenerId();

    	String descripcionTrim = descripcion.trim();

    	// control de duplicado
    	if (categoriaRepository.existePorDescricion(descripcionTrim, usuarioId)) {
        	throw new ConflictException("Ya existe una Categoria con esa descripcion");
        }   
    	
    	CategoriaGasto categoria = CategoriaGasto.crear(
    			new UsuarioId(usuarioId),
    			new Descripcion(descripcionTrim),
    			Origen.USUARIO,
    			favorita,
    		   	new Fecha(LocalDateTime.now())
        );

    	CategoriaGasto guardada = categoriaRepository.guardar(categoria);
        
        return CategoriaGastoResponse.from(guardada);
    }
}