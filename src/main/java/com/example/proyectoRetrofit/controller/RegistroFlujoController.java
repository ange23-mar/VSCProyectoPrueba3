package com.example.proyectoRetrofit.controller;


import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.service.RegistroFlujoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//http://localhost:8080/api/flujos
@RestController
@RequestMapping("/api/flujos")
public class RegistroFlujoController {

    private final RegistroFlujoService service;

    public RegistroFlujoController(RegistroFlujoService service) { this.service = service; }

    @GetMapping
    public List<RegistroFlujoResponse> listar(@RequestParam(defaultValue = "0") Long desde) {
        return service.listarDesde(desde);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistroFlujoResponse crear(@Valid @RequestBody RegistroFlujoRequest req) {
        return service.crear(req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}

