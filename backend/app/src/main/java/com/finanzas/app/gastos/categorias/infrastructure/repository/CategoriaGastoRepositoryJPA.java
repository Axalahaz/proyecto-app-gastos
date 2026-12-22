package com.finanzas.app.gastos.categorias.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.finanzas.app.gastos.categorias.infrastructure.CategoriaGastoEntityJPA;
import com.finanzas.app.shared.domain.enums.Origen;

public interface CategoriaGastoRepositoryJPA extends JpaRepository<CategoriaGastoEntityJPA, Long>{

	List<CategoriaGastoEntityJPA> findAllByUsuarioIdOrderByNombreAsc(Long usuarioId);
	
	@Modifying
	@Query("""
		    DELETE FROM CategoriaGastoEntityJPA cg
		    WHERE cg.id = :categoriaId
		      AND cg.usuarioId = :usuarioId
		      AND cg.origen = :origen
		""")
	int eliminar(
			@Param("categoriaId") Long categoriaId,
			@Param("usuarioId") Long usuarioId,
		    @Param("origen") Origen tipoSistema
			);

	@Query("""
		    SELECT cg
		    FROM CategoriaGastoEntityJPA cg
		    WHERE cg.usuarioId = :usuarioId
		        OR cg.origen = :origen
		    ORDER BY cg.nombre ASC
		""")
		List<CategoriaGastoEntityJPA> listarTodos(
			@Param("usuarioId") Long usuarioId,
		    @Param("origen") Origen tipoSistema
			);

	@Query("""
		    SELECT cg
		    FROM CategoriaGastoEntityJPA cg
		    WHERE cg.id = :categoriaId
		      AND (cg.usuarioId = :usuarioId OR cg.origen = :origen)
		    """)
		Optional<CategoriaGastoEntityJPA> buscarPorId(
			@Param("categoriaId") Long categoriaId,
		    @Param("usuarioId") Long usuarioId,
		    @Param("origen") Origen tipoSistema
			);

	@Query("""
		    SELECT CASE WHEN COUNT(cg) > 0 THEN true ELSE false END
		    FROM CategoriaGastoEntityJPA cg
		    WHERE cg.id = :categoriaId
		      AND (cg.usuarioId = :usuarioId OR cg.origen = :origen)
		    """)
		boolean existePorId(
		    @Param("categoriaId") Long categoriaId,
		    @Param("usuarioId") Long usuarioId,
		    @Param("origen") Origen tipoSistema
		);
	
	@Query("""
		    SELECT CASE WHEN COUNT(cg) > 0 THEN true ELSE false END
		    FROM CategoriaGastoEntityJPA cg
		    WHERE cg.descripcion = :descripcion
		      AND (cg.usuarioId = :usuarioId OR cg.origen = :origen)
		    """)
		boolean existePorDescricion(
				@Param("descripcion") String descripcion,
			    @Param("usuarioId") Long usuarioId,
			    @Param("origen") Origen tipoSistema
			);
	
	// ---------------------------------------
	// ELIMINACION DE DATOS AL BORRAR USUARIO
	
	@Modifying(
		    flushAutomatically = true,
		    clearAutomatically = true
		)
	@Query("""
		    DELETE FROM CategoriaGastoEntityJPA cg
		    WHERE cg.usuarioId = :usuarioId
			    AND cg.origen = :origen
		""")
	int eliminarDatosDeUsuario(
			@Param("usuarioId") Long usuarioId,
			@Param("origen") Origen tipoSistema
			);
	
	// ---------------------------------------
}
