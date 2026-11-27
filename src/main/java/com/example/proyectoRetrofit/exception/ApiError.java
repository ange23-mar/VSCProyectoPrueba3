package com.example.proyectoRetrofit.exception;


import java.time.Instant;
import java.util.List;

/** Cuerpo JSON uniforme para todos los errores. Android lo lee con errorBody(). */
public record ApiError(int status, String error, String mensaje, List<String> detalles, Instant timestamp) {
    public static ApiError de(int status, String error, String mensaje, List<String> detalles) {
        return new ApiError(status, error, mensaje, detalles, Instant.now());
    }
}
