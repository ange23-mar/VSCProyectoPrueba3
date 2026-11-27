package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.Acceso;
///Un record disponible desde Java  es una clase especial diseñada exclusivamente para transportar datos inmutable metodos atributos constructor
public record AccesoResponse(Integer id, String nombreAcceso, String ubicacionDescripcion) {
    public static AccesoResponse desde(Acceso a) {
        return new AccesoResponse(a.getId(), a.getNombreAcceso(), a.getUbicacionDescripcion());
    }
}

