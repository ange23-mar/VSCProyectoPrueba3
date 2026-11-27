package com.example.proyectoRetrofit.controller;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.*;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Prueba HTTP sin levantar Spring completo ni la BD (standalone). */
@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock UsuarioService service;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new UsuarioController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void registro_valido_devuelve201() throws Exception {
        when(service.registrar(any())).thenReturn(new UsuarioResponse(
                1, "Ana", "ana@mail.com", RolUsuario.CLIENTE, TipoFlujo.COMPRA, RangoEtario.SIN_DATO, null));

        mvc.perform(post("/api/usuarios/registro").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre":"Ana","email":"ana@mail.com","password":"123456","rol":"CLIENTE"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.password").doesNotExist());
    }

    @Test
    void registro_emailInvalido_devuelve400() throws Exception {
        mvc.perform(post("/api/usuarios/registro").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre":"Ana","email":"no-es-email","password":"123456","rol":"CLIENTE"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").value("Datos inválidos"));
    }

    @Test
    void registro_emailDuplicado_devuelve409() throws Exception {
        when(service.registrar(any())).thenThrow(new RecursoDuplicadoException("Ya existe"));

        mvc.perform(post("/api/usuarios/registro").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nombre":"Ana","email":"ana@mail.com","password":"123456","rol":"CLIENTE"}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void login_incorrecto_devuelve401() throws Exception {
        when(service.login(any())).thenThrow(new CredencialesInvalidasException());

        mvc.perform(post("/api/usuarios/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"a@a.com\",\"password\":\"x\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void obtener_inexistente_devuelve404() throws Exception {
        when(service.obtener(99)).thenThrow(new RecursoNoEncontradoException("no existe"));
        mvc.perform(get("/api/usuarios/99")).andExpect(status().isNotFound());
    }
}
