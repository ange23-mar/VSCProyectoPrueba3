package com.example.proyectoRetrofit.dto;

import jakarta.validation.constraints.NotBlank;

////Un record  es una clase especial diseñada exclusivamente para transportar datos inmutable metodos atributos constructor
public record LoginRequest(
         @NotBlank(message = "El email es obligatorio") String email,
         @NotBlank(message = "La contraseña es obligatoria") String password) {
         
}
