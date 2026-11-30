package com.example.proyectoRetrofit.controller;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.service.MovimientoClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//http://localhost:8080/api/movimientos
@RestController
@RequestMapping("/api/movimientos")
public class MovimientoClienteController {

    private final MovimientoClienteService service;

    public MovimientoClienteController(MovimientoClienteService service) { this.service = service; }

    @GetMapping
    public List<MovimientoResponse> listar(@RequestParam(defaultValue = "0") Long desde,
                                           @RequestParam(required = false) Integer usuarioId) {
        return service.listar(desde, usuarioId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimientoResponse registrar(@Valid @RequestBody MovimientoRequest req) {
        return service.registrar(req);
    }
}
