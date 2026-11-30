package com.example.proyectoRetrofit.dto;

import com.example.proyectoRetrofit.model.*;

public record MovimientoResponse(
        Long id, Integer usuarioId, Integer accesoId,
        TipoMovimiento tipoMovimiento, TipoFlujo motivo, Long fechaHora) {

    public static MovimientoResponse desde(MovimientoCliente m) {
        return new MovimientoResponse(m.getId(), m.getUsuario().getId(), m.getAcceso().getId(),
                m.getTipoMovimiento(), m.getMotivo(), m.getFechaHora());
    }
}

