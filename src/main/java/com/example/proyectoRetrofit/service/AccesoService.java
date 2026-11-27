package com.example.proyectoRetrofit.service;


import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.model.Acceso;
import com.example.proyectoRetrofit.repository.AccesoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccesoService {

    private final AccesoRepository repo;

    public AccesoService(AccesoRepository repo) { this.repo = repo; }

    @Transactional(readOnly = true)
    public List<AccesoResponse> listar() {
        return repo.findAllByOrderByNombreAccesoAsc().stream().map(AccesoResponse::desde).toList();
    }

    @Transactional(readOnly = true)
    public AccesoResponse obtener(Integer id) { return AccesoResponse.desde(buscar(id)); }

    @Transactional
    public AccesoResponse crear(AccesoRequest req) {
        Acceso a = new Acceso();
        a.setNombreAcceso(req.nombreAcceso());
        a.setUbicacionDescripcion(req.ubicacionDescripcion());
        return AccesoResponse.desde(repo.save(a));
    }

    @Transactional
    public AccesoResponse actualizar(Integer id, AccesoRequest req) {
        Acceso a = buscar(id);
        a.setNombreAcceso(req.nombreAcceso());
        a.setUbicacionDescripcion(req.ubicacionDescripcion());
        return AccesoResponse.desde(repo.save(a));
    }

    @Transactional
    public void eliminar(Integer id) { repo.delete(buscar(id)); }

    private Acceso buscar(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Acceso " + id + " no encontrado"));
    }
}
