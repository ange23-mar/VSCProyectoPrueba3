package com.example.proyectoRetrofit.controller;

import java.util.List;
import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
//http://localhost:8080/api/usuarios/1
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) { this.service = service; }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse registrar(@Valid @RequestBody RegistroUsuarioRequest req) {
        return service.registrar(req);
    }

    @PostMapping("/login")
    public UsuarioResponse login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar();
    }   
    

    @GetMapping("/{id}")
    public UsuarioResponse obtener(@PathVariable Integer id) { return service.obtener(id); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
