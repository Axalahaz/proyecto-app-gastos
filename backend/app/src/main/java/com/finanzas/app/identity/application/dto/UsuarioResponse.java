package com.finanzas.app.identity.application.dto;

import java.time.LocalDateTime;

import com.finanzas.app.identity.domain.Usuario;
import com.finanzas.app.shared.domain.vo.Fecha;

public record UsuarioResponse (
	
	Long id,
	String nombreUsuario,
    String email,
    Boolean activo,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaModificacion,
    LocalDateTime fechaCambioPassword
) {
	
	public static UsuarioResponse from(Usuario usuario) {
    	
    	return new UsuarioResponse(
        		usuario.getId(),
        		usuario.getNombreUsuario(),
        		usuario.getEmail().value(),
        		usuario.isActivo(),
        		usuario.getFechaCreacion().value(),
        		Fecha.toPrimitive(usuario.getFechaModificacion()),
        		Fecha.toPrimitive(usuario.getFechaCambioPassword())
        		);
    }
	
}