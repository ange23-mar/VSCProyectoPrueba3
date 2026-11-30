package com.example.proyectoRetrofit.config;

import com.example.proyectoRetrofit.model.Acceso;
import com.example.proyectoRetrofit.repository.AccesoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/** Crea los mismos 4 accesos que Room (ids 1 a 4), solo si la tabla está vacía. */
@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarAccesos(AccesoRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        acceso("Acceso 1", "Mall - entrada principal"),
                        acceso("Acceso 2", "Mall - entrada lateral"),
                        acceso("Acceso 3", "Tienda vecina (mejoramiento del hogar)"),
                        acceso("Acceso 4", "Estacionamiento")));
            }
        };
    }

    private Acceso acceso(String nombre, String ubicacion) {
        Acceso a = new Acceso();
        a.setNombreAcceso(nombre);
        a.setUbicacionDescripcion(ubicacion);
        return a;
    }
}
