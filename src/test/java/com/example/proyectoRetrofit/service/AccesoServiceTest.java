package com.example.proyectoRetrofit.service;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.model.Acceso;
import com.example.proyectoRetrofit.repository.AccesoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccesoServiceTest {

    @Mock AccesoRepository repo;

    private Acceso acceso(int id, String nombre) {
        Acceso a = new Acceso();
        a.setId(id); a.setNombreAcceso(nombre); a.setUbicacionDescripcion("Norte");
        return a;
    }

    @Test
    void listar_devuelveTodos() {
        when(repo.findAllByOrderByNombreAccesoAsc()).thenReturn(List.of(acceso(1, "A"), acceso(2, "B")));
        assertEquals(2, new AccesoService(repo).listar().size());
    }

    @Test
    void crear_guardaYDevuelveId() {
        when(repo.save(any(Acceso.class))).thenAnswer(inv -> {
            Acceso a = inv.getArgument(0);
            a.setId(7);
            return a;
        });
        AccesoResponse res = new AccesoService(repo).crear(new AccesoRequest("Puerta 1", "Norte"));
        assertEquals(7, res.id());
        assertEquals("Puerta 1", res.nombreAcceso());
    }

    @Test
    void eliminar_inexistente_lanzaNoEncontrado() {
        when(repo.findById(5)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> new AccesoService(repo).eliminar(5));
        verify(repo, never()).delete(any());
    }

    @Test
    void eliminar_existente_borra() {
        Acceso a = acceso(1, "A");
        when(repo.findById(1)).thenReturn(Optional.of(a));
        new AccesoService(repo).eliminar(1);
        verify(repo).delete(a);
    }
}
