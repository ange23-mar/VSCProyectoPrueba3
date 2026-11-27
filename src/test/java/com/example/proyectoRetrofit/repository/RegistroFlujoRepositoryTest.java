package com.example.proyectoRetrofit.repository;

import com.example.proyectoRetrofit.model.Acceso;
import com.example.proyectoRetrofit.model.RangoEtario;
import com.example.proyectoRetrofit.model.RegistroFlujo;
import com.example.proyectoRetrofit.model.TipoFlujo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Usa H2 en memoria (src/test/resources/application.properties). @Transactional deshace cada test. */
@SpringBootTest
@Transactional
class RegistroFlujoRepositoryTest {

    @Autowired RegistroFlujoRepository flujoRepo;
    @Autowired AccesoRepository accesoRepo;

    Acceso acceso;

    @BeforeEach
    void setUp() {
        Acceso a = new Acceso();
        a.setNombreAcceso("Puerta 1");
        a.setUbicacionDescripcion("Norte");
        acceso = accesoRepo.save(a);
    }

    private RegistroFlujo guardar(long fechaHora, int cantidad) {
        RegistroFlujo r = new RegistroFlujo();
        r.setAcceso(acceso);
        r.setFechaHora(fechaHora);
        r.setTipoFlujo(TipoFlujo.TRANSITO);
        r.setRangoEtario(RangoEtario.ADULTO_18_29);
        r.setCantidad(cantidad);
        return flujoRepo.save(r);
    }

    @Test
    void guardar_asignaIdAutogenerado() {
        RegistroFlujo r = guardar(1000L, 2);
        assertTrue(r.getId() != null && r.getId() > 0);
    }

    @Test
    void buscarDesde_filtraPorFecha() {
        guardar(1000L, 1);
        guardar(2000L, 2);
        guardar(3000L, 3);

        List<RegistroFlujo> res = flujoRepo
                .findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(2000L, PageRequest.of(0, 200));

        assertEquals(2, res.size());
    }

    @Test
    void buscarDesde_ordenaDelMasRecienteAlMasAntiguo() {
        guardar(1000L, 1);
        guardar(3000L, 3);
        guardar(2000L, 2);

        List<RegistroFlujo> res = flujoRepo
                .findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(0L, PageRequest.of(0, 200));

        assertEquals(3000L, res.get(0).getFechaHora());
        assertEquals(2000L, res.get(1).getFechaHora());
        assertEquals(1000L, res.get(2).getFechaHora());
    }

    @Test
    void buscarDesde_respetaElLimiteDeLaPagina() {
        for (int i = 1; i <= 5; i++) guardar(i * 1000L, i);

        List<RegistroFlujo> res = flujoRepo
                .findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(0L, PageRequest.of(0, 2));

        assertEquals(2, res.size());
    }

    @Test
    void buscarDesde_sinResultados_devuelveListaVacia() {
        guardar(1000L, 1);

        List<RegistroFlujo> res = flujoRepo
                .findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(9999L, PageRequest.of(0, 200));

        assertTrue(res.isEmpty());
    }
}
