package com.example.proyectoRetrofit.dto;

import jakarta.validation.constraints.NotBlank;
////Un record disponible desde Java  es una clase especial diseñada exclusivamente para transportar datos inmutable metodos atributos constructor
public record AccesoRequest(
        @NotBlank(message = "El nombre del acceso es obligatorio") String nombreAcceso,
        @NotBlank(message = "La ubicación es obligatoria") String ubicacionDescripcion) {
}
