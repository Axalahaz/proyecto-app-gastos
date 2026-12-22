package com.finanzas.app.gastos.categorias.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.finanzas.app.gastos.categorias.domain.CategoriaGasto;
import com.finanzas.app.gastos.categorias.domain.CategoriaGastoRepository;
import com.finanzas.app.gastos.categorias.infrastructure.CategoriaGastoEntityJPA;
import com.finanzas.app.gastos.categorias.infrastructure.CategoriaGastoMapper;
import com.finanzas.app.shared.domain.enums.Origen;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CategoriaGastoRepositoryImpl implements CategoriaGastoRepository {

	private final CategoriaGastoRepositoryJPA jpaRepository;
	private final CategoriaGastoMapper categoriaGastoMapper;
	
	@Override
	public CategoriaGasto guardar(CategoriaGasto categoria) {
		CategoriaGastoEntityJPA entity = categoriaGastoMapper.mapToEntity(categoria);
		CategoriaGastoEntityJPA guardado = jpaRepository.save(entity);
		return categoriaGastoMapper.mapToDomain(guardado);
	}
	
	@Override
	public Optional<CategoriaGasto> buscarPorId(Long categoriaId, Long usuarioId) {
		return jpaRepository.buscarPorId(categoriaId, usuarioId, Origen.SISTEMA)
				.map(categoriaGastoMapper::mapToDomain);
	}

	@Override
	public List<CategoriaGasto> listarTodos(Long usuarioId) {
		return jpaRepository.listarTodos(usuarioId, Origen.SISTEMA)
				.stream()
				.map(categoriaGastoMapper::mapToDomain)
				.toList();
	}


	@Override
	public int eliminar(Long categoriaId, Long usuarioId) {
		return jpaRepository.eliminar(categoriaId, usuarioId, Origen.USUARIO);		
		
	}

	@Override
	public boolean existePorDescricion(String descripcion, Long usuarioId) {
		return jpaRepository.existePorDescricion(descripcion, usuarioId, Origen.SISTEMA);
	}
	
	@Override
	public boolean existePorId(Long categoriaId, Long usuarioId) {
		return jpaRepository.existePorId(categoriaId, usuarioId, Origen.SISTEMA);
	}

	@Override
	public int eliminarDatosDeUsuario(Long usuarioId) {
		return jpaRepository.eliminarDatosDeUsuario(usuarioId, Origen.USUARIO);
	}
}
