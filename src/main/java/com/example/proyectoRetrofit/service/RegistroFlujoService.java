package com.example.proyectoRetrofit.service;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistroFlujoService {

    private final RegistroFlujoRepository flujoRepo;
    private final AccesoRepository accesoRepo;
    private final UsuarioRepository usuarioRepo;

    public RegistroFlujoService(RegistroFlujoRepository flujoRepo, AccesoRepository accesoRepo,
                                UsuarioRepository usuarioRepo) {
        this.flujoRepo = flujoRepo;
        this.accesoRepo = accesoRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @Transactional
    public RegistroFlujoResponse crear(RegistroFlujoRequest req) {
        Acceso acceso = accesoRepo.findById(req.accesoId()).orElseThrow(
                () -> new RecursoNoEncontradoException("Acceso " + req.accesoId() + " no encontrado"));
        Usuario usuario = null;
        if (req.usuarioId() != null) {
            usuario = usuarioRepo.findById(req.usuarioId()).orElseThrow(
                    () -> new RecursoNoEncontradoException("Usuario " + req.usuarioId() + " no encontrado"));
        }
        RegistroFlujo r = new RegistroFlujo();
        r.setAcceso(acceso);
        r.setUsuario(usuario);
        r.setFechaHora(req.fechaHora() != null ? req.fechaHora() : System.currentTimeMillis());
        r.setTipoFlujo(req.tipoFlujo());
        r.setRangoEtario(req.rangoEtario() == null ? RangoEtario.SIN_DATO : req.rangoEtario());
        r.setCantidad(req.cantidad());
        r.setFotoUri(req.fotoUri());
        return RegistroFlujoResponse.desde(flujoRepo.save(r));
    }

    @Transactional(readOnly = true)
    public List<RegistroFlujoResponse> listarDesde(Long desde) {
        return flujoRepo.findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(desde, PageRequest.of(0, 200))
                .stream().map(RegistroFlujoResponse::desde).toList();
    }

    @Transactional
    public void eliminar(Long id) {
        RegistroFlujo r = flujoRepo.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException("Registro " + id + " no encontrado"));
        flujoRepo.delete(r);
    }
}
