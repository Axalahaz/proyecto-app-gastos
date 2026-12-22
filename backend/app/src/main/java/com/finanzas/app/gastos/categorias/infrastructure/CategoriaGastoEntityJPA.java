package com.finanzas.app.gastos.categorias.infrastructure;

import java.time.LocalDateTime;

import com.finanzas.app.shared.domain.enums.Origen;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
		name = "categorias_gastos",
		indexes = {
		        @Index(
		            name = "idx_categoria_tipo",
		            columnList = "origen"
		        ),
		}
	)
public class CategoriaGastoEntityJPA {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "usuario_id")
	private Long usuarioId;
    
	@Column(nullable = false)
    private String descripcion;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "origen", nullable = false)
	private Origen origen;
	
	@Column(nullable = false)
    private boolean favorita;
	
	@Column(name = "fecha_creacion", nullable = false)
	private LocalDateTime fechaCreacion;
    
    // ----------------------------------
    // OF

    public static CategoriaGastoEntityJPA of(
    		Long id,
    		Long usuarioId,
    		String descripcion,
    		Origen origen,
    		boolean favorita,
    		LocalDateTime fechaCreacion
    		) {
    	CategoriaGastoEntityJPA entity = new CategoriaGastoEntityJPA();
    	
    	entity.id = id;
    	entity.usuarioId = usuarioId;
    	entity.descripcion = descripcion;
    	entity.origen = origen;
    	entity.favorita = favorita;
    	entity.fechaCreacion = fechaCreacion;
    	return entity;
    }
    
}