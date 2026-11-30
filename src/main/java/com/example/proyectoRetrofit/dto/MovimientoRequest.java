package com.example.proyectoRetrofit.dto;


import com.example.proyectoRetrofit.model.*;
import jakarta.validation.constraints.NotNull;

public record MovimientoRequest(
        @NotNull(message = "usuarioId es obligatorio") Integer usuarioId,
        @NotNull(message = "accesoId es obligatorio") Integer accesoId,
        @NotNull(message = "tipoMovimiento es obligatorio") TipoMovimiento tipoMovimiento,
        @NotNull(message = "motivo es obligatorio") TipoFlujo motivo,
        Long fechaHora) { // si viene null el servidor usa la hora actual
}