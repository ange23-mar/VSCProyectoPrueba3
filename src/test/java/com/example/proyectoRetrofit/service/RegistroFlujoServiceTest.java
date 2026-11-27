package com.example.proyectoRetrofit.service;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.*;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.eq;
import java.util.List;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegistroFlujoServiceTest {

    @Mock RegistroFlujoRepository flujoRepo;
    @Mock AccesoRepository accesoRepo;
    @Mock UsuarioRepository usuarioRepo;

    private RegistroFlujoService service() {
        return new RegistroFlujoService(flujoRepo, accesoRepo, usuarioRepo);
    }

    @Test
    void crear_conAccesoValido_guardaRegistro() {
        Acceso a = new Acceso();
        a.setId(1);
        when(accesoRepo.findById(1)).thenReturn(Optional.of(a));
        when(flujoRepo.save(any(RegistroFlujo.class))).thenAnswer(inv -> {
            RegistroFlujo r = inv.getArgument(0);
            r.setId(10L);
            return r;
        });

        RegistroFlujoResponse res = service().crear(
                new RegistroFlujoRequest(1, null, TipoFlujo.TRANSITO, null, 3, null, null));

        assertEquals(10L, res.id());
        assertEquals(RangoEtario.SIN_DATO, res.rangoEtario()); // valor por defecto
        assertNotNull(res.fechaHora());                         // el servidor pone la hora
    }

    @Test
    void crear_accesoInexistente_lanzaNoEncontrado() {
        when(accesoRepo.findById(9)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> service().crear(
                new RegistroFlujoRequest(9, null, TipoFlujo.COMPRA, null, 1, null, null)));
        verify(flujoRepo, never()).save(any());
    }

    @Test
    void eliminar_inexistente_lanzaNoEncontrado() {
        when(flujoRepo.findById(3L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> service().eliminar(3L));
    }

    @Test
    void listarDesde_devuelveRegistrosMapeados() {
        Acceso a = new Acceso();
        a.setId(1);
        RegistroFlujo r = new RegistroFlujo();
        r.setId(1L); r.setAcceso(a); r.setFechaHora(1000L);
        r.setTipoFlujo(TipoFlujo.COMPRA); r.setRangoEtario(RangoEtario.SIN_DATO); r.setCantidad(2);
        when(flujoRepo.findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(eq(0L), any()))
                .thenReturn(List.of(r));

        List<RegistroFlujoResponse> res = service().listarDesde(0L);

        assertEquals(1, res.size());
        assertEquals(TipoFlujo.COMPRA, res.get(0).tipoFlujo());
    }
}
