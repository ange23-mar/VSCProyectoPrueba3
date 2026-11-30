package com.example.proyectoRetrofit.controller;


import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.service.AccesoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//http://localhost:8080/api/accesos
@RestController
@RequestMapping("/api/accesos")
public class AccesoController {

    private final AccesoService service;

    public AccesoController(AccesoService service) { this.service = service; }

    @GetMapping
    public List<AccesoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public AccesoResponse obtener(@PathVariable Integer id) { return service.obtener(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccesoResponse crear(@Valid @RequestBody AccesoRequest req) { return service.crear(req); }

    @PutMapping("/{id}")
    public AccesoResponse actualizar(@PathVariable Integer id, @Valid @RequestBody AccesoRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
