package com.example.proyectoRetrofit.repository;

import com.example.proyectoRetrofit.model.RegistroFlujo;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
////Esa línea crea el puente de comunicación directa con tu base de datos para la tabla RegistroFlujo
public interface RegistroFlujoRepository extends JpaRepository<RegistroFlujo, Long> {
    // Equivale a getDesde() del DAO de Room
    List<RegistroFlujo> findByFechaHoraGreaterThanEqualOrderByFechaHoraDesc(Long desde, Pageable pageable);
}
