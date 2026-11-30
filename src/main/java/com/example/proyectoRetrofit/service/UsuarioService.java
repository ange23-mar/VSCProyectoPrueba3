package com.example.proyectoRetrofit.service;

import java.util.List;
import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.*;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }
//lee datos @transactional 
    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repo.findAll().stream()
                .map(UsuarioResponse::desde)
                .toList();
    }

    @Transactional
    public UsuarioResponse registrar(RegistroUsuarioRequest req) {
        if (repo.existsByEmail(req.email())) {
            throw new RecursoDuplicadoException("Ya existe un usuario con el email " + req.email());
        }
        Usuario u = new Usuario();
        u.setNombre(req.nombre());
        u.setEmail(req.email());
        u.setPassword(encoder.encode(req.password()));
        u.setRol(req.rol());
        u.setTipoCliente(req.tipoCliente());
        u.setRangoEtario(req.rangoEtario() == null ? RangoEtario.SIN_DATO : req.rangoEtario());
        u.setFotoPerfilUri(req.fotoPerfilUri());
        return UsuarioResponse.desde(repo.save(u));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse login(LoginRequest req) {
        Usuario u = repo.findByEmail(req.email()).orElseThrow(CredencialesInvalidasException::new);
        if (!encoder.matches(req.password(), u.getPassword())) {
            throw new CredencialesInvalidasException();
        }
        return UsuarioResponse.desde(u);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repo.findAll().stream().map(UsuarioResponse::desde).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse obtener(Integer id) {
        return UsuarioResponse.desde(buscar(id));
    }

    @Transactional
    public UsuarioResponse actualizarFoto(Integer id, String uri) {
        Usuario u = buscar(id);
        u.setFotoPerfilUri(uri);
        return UsuarioResponse.desde(repo.save(u));
    }

    @Transactional
    public void eliminar(Integer id) {
        Usuario u = buscar(id);
        repo.delete(u);
    }

    private Usuario buscar(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario " + id + " no encontrado"));
    }
}

