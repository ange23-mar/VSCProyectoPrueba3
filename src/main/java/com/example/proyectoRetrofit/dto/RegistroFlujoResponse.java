package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.*;

public record RegistroFlujoResponse(
        Long id, Integer accesoId, Long fechaHora, TipoFlujo tipoFlujo,
        RangoEtario rangoEtario, Integer cantidad, String fotoUri, Integer usuarioId) {

    public static RegistroFlujoResponse desde(RegistroFlujo r) {
        return new RegistroFlujoResponse(r.getId(), r.getAcceso().getId(), r.getFechaHora(),
                r.getTipoFlujo(), r.getRangoEtario(), r.getCantidad(), r.getFotoUri(),
                r.getUsuario() == null ? null : r.getUsuario().getId());
    }
}

