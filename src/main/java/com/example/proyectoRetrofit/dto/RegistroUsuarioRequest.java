package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.*;
import jakarta.validation.constraints.*;

public record RegistroUsuarioRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        @NotBlank(message = "El email es obligatorio") @Email(message = "Email inválido") String email,
        @NotBlank(message = "La contraseña es obligatoria") @Size(min = 6, message = "Mínimo 6 caracteres") String password,
        @NotNull(message = "El rol es obligatorio") RolUsuario rol,
        TipoFlujo tipoCliente,
        RangoEtario rangoEtario,
        String fotoPerfilUri) {
}
