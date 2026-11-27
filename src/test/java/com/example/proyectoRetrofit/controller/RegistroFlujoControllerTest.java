package com.example.proyectoRetrofit.controller;

import com.example.proyectoRetrofit.dto.RegistroFlujoResponse;
import com.example.proyectoRetrofit.exception.GlobalExceptionHandler;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.model.RangoEtario;
import com.example.proyectoRetrofit.model.TipoFlujo;
import com.example.proyectoRetrofit.service.RegistroFlujoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class RegistroFlujoControllerTest {

    @Mock RegistroFlujoService service;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new RegistroFlujoController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    private RegistroFlujoResponse respuesta() {
        return new RegistroFlujoResponse(1L, 1, 1000L, TipoFlujo.TRANSITO,
                RangoEtario.SIN_DATO, 3, null, null);
    }

    @Test
    void listar_devuelve200ConRegistros() throws Exception {
        when(service.listarDesde(0L)).thenReturn(List.of(respuesta()));

        mvc.perform(get("/api/flujos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].tipoFlujo").value("TRANSITO"));
    }

    @Test
    void crear_valido_devuelve201() throws Exception {
        when(service.crear(any())).thenReturn(respuesta());

        mvc.perform(post("/api/flujos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accesoId\":1,\"tipoFlujo\":\"TRANSITO\",\"cantidad\":3}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cantidad").value(3));
    }

    @Test
    void crear_cantidadNegativa_devuelve400() throws Exception {
        mvc.perform(post("/api/flujos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accesoId\":1,\"tipoFlujo\":\"COMPRA\",\"cantidad\":-2}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void crear_tipoFlujoInvalido_devuelve400() throws Exception {
        mvc.perform(post("/api/flujos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accesoId\":1,\"tipoFlujo\":\"VOLANDO\",\"cantidad\":1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void crear_accesoInexistente_devuelve404() throws Exception {
        when(service.crear(any())).thenThrow(new RecursoNoEncontradoException("Acceso 9 no encontrado"));

        mvc.perform(post("/api/flujos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accesoId\":9,\"tipoFlujo\":\"COMPRA\",\"cantidad\":1}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminar_devuelve204() throws Exception {
        mvc.perform(delete("/api/flujos/1")).andExpect(status().isNoContent());
    }

    @Test
    void eliminar_inexistente_devuelve404() throws Exception {
        doThrow(new RecursoNoEncontradoException("no existe")).when(service).eliminar(5L);

        mvc.perform(delete("/api/flujos/5")).andExpect(status().isNotFound());
    }
}
