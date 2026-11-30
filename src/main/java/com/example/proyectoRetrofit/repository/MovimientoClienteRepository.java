package com.example.proyectoRetrofit.repository;

import com.example.proyectoRetrofit.model.MovimientoCliente;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimientoClienteRepository extends JpaRepository<MovimientoCliente, Long> {
    List<MovimientoCliente> findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(Long desde, Pageable pageable);

    List<MovimientoCliente> findByUsuarioIdOrderByFechaHoraDescIdDesc(Integer usuarioId, Pageable pageable);
}
