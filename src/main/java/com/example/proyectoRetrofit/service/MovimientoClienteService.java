package com.example.proyectoRetrofit.service;


import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.RecursoNoEncontradoException;
import com.example.proyectoRetrofit.exception.ReglaNegocioException;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovimientoClienteService {

    private final MovimientoClienteRepository movimientoRepo;
    private final RegistroFlujoRepository flujoRepo;
    private final AccesoRepository accesoRepo;
    private final UsuarioRepository usuarioRepo;

    public MovimientoClienteService(MovimientoClienteRepository movimientoRepo, RegistroFlujoRepository flujoRepo,
                                    AccesoRepository accesoRepo, UsuarioRepository usuarioRepo) {
        this.movimientoRepo = movimientoRepo;
        this.flujoRepo = flujoRepo;
        this.accesoRepo = accesoRepo;
        this.usuarioRepo = usuarioRepo;
    }

    /**
     * Registra un INGRESO o SALIDA. Igual que en Room: un INGRESO además crea un registro_flujo
     * (cantidad 1, con el motivo y el rango etario del cliente), por eso aparece en GET /api/flujos.
     * La validación "ya estás dentro / no has ingresado" la hace la app (es la fuente de verdad
     * offline); aquí solo se guarda lo que llega para que ambos lados no se desincronicen.
     */
    @Transactional
    public MovimientoResponse registrar(MovimientoRequest req) {
        Usuario usuario = usuarioRepo.findById(req.usuarioId()).orElseThrow(
                () -> new RecursoNoEncontradoException("Usuario " + req.usuarioId() + " no encontrado"));
        if (usuario.getRol() != RolUsuario.CLIENTE) {
            throw new ReglaNegocioException("Solo los clientes registran ingresos y salidas");
        }
        Acceso acceso = accesoRepo.findById(req.accesoId()).orElseThrow(
                () -> new RecursoNoEncontradoException("Acceso " + req.accesoId() + " no encontrado"));

        long ahora = req.fechaHora() != null ? req.fechaHora() : System.currentTimeMillis();

        MovimientoCliente m = new MovimientoCliente();
        m.setUsuario(usuario);
        m.setAcceso(acceso);
        m.setTipoMovimiento(req.tipoMovimiento());
        m.setMotivo(req.motivo());
        m.setFechaHora(ahora);
        MovimientoCliente guardado = movimientoRepo.save(m);

        if (req.tipoMovimiento() == TipoMovimiento.INGRESO) {
            RegistroFlujo f = new RegistroFlujo();
            f.setAcceso(acceso);
            f.setUsuario(usuario);
            f.setFechaHora(ahora);
            f.setTipoFlujo(req.motivo());
            f.setRangoEtario(usuario.getRangoEtario() == null ? RangoEtario.SIN_DATO : usuario.getRangoEtario());
            f.setCantidad(1);
            flujoRepo.save(f);
        }
        return MovimientoResponse.desde(guardado);
    }

    @Transactional(readOnly = true)
    public List<MovimientoResponse> listar(Long desde, Integer usuarioId) {
        var pagina = PageRequest.of(0, 200);
        var lista = usuarioId != null
                ? movimientoRepo.findByUsuarioIdOrderByFechaHoraDescIdDesc(usuarioId, pagina)
                : movimientoRepo.findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(desde, pagina);
        return lista.stream().map(MovimientoResponse::desde).toList();
    }
}

