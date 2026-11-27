package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.*;

/** Nunca incluye la contraseña. */
public record UsuarioResponse(
        Integer id, String nombre, String email, RolUsuario rol,
        TipoFlujo tipoCliente, RangoEtario rangoEtario, String fotoPerfilUri) {

    public static UsuarioResponse desde(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getEmail(), u.getRol(),
                u.getTipoCliente(), u.getRangoEtario(), u.getFotoPerfilUri());
    }
}
