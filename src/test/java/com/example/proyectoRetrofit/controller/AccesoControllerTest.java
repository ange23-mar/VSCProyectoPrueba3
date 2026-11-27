package com.example.proyectoRetrofit.controller;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.*;
import com.example.proyectoRetrofit.service.AccesoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.eq;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AccesoControllerTest {

    @Mock AccesoService service;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new AccesoController(service))
                .setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    @Test
    void listar_devuelve200ConLista() throws Exception {
        when(service.listar()).thenReturn(List.of(new AccesoResponse(1, "Puerta 1", "Norte")));
        mvc.perform(get("/api/accesos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombreAcceso").value("Puerta 1"));
    }

    @Test
    void crear_valido_devuelve201() throws Exception {
        when(service.crear(any())).thenReturn(new AccesoResponse(2, "Puerta 2", "Sur"));
        mvc.perform(post("/api/accesos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombreAcceso\":\"Puerta 2\",\"ubicacionDescripcion\":\"Sur\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2));
    }

    @Test
    void crear_sinNombre_devuelve400() throws Exception {
        mvc.perform(post("/api/accesos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombreAcceso\":\"\",\"ubicacionDescripcion\":\"Sur\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void obtener_inexistente_devuelve404() throws Exception {
        when(service.obtener(9)).thenThrow(new RecursoNoEncontradoException("no existe"));
        mvc.perform(get("/api/accesos/9")).andExpect(status().isNotFound());
    }

    @Test
    void eliminar_devuelve204() throws Exception {
        mvc.perform(delete("/api/accesos/1")).andExpect(status().isNoContent());
    }

    @Test
    void actualizar_valido_devuelve200() throws Exception {
        when(service.actualizar(eq(1), any())).thenReturn(new AccesoResponse(1, "Nueva", "Sur"));

        mvc.perform(put("/api/accesos/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombreAcceso\":\"Nueva\",\"ubicacionDescripcion\":\"Sur\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombreAcceso").value("Nueva"));
    }
}
