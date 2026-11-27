package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.*;
import jakarta.validation.constraints.*;
//Un record disponible desde Java  es una clase especial diseñada exclusivamente para transportar datos inmutable metodos atributos constructor
public record RegistroFlujoRequest(
        @NotNull(message = "accesoId es obligatorio") Integer accesoId,
        Long fechaHora, // si viene null el servidor usa la hora actual
        @NotNull(message = "tipoFlujo es obligatorio") TipoFlujo tipoFlujo,
        RangoEtario rangoEtario,
        @NotNull(message = "cantidad es obligatoria") @Positive(message = "La cantidad debe ser mayor a 0") Integer cantidad,
        String fotoUri,
        Integer usuarioId) {
}
