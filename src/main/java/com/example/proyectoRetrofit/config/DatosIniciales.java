package com.example.proyectoRetrofit.config;

import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.AccesoRepository;
import com.example.proyectoRetrofit.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

/**
 * Datos base iguales a los que Room crea en el teléfono:
 *  - 4 accesos (ids 1 a 4), solo si la tabla está vacía.
 *  - 2 usuarios de prueba (ids 1 y 2 en una BD nueva), para que el login por la API funcione.
 */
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

    @Bean
    CommandLineRunner cargarUsuariosDePrueba(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            crearSiNoExiste(repo, encoder, "Administrador", "admin@rinconsur.cl", "admin123",
                    RolUsuario.ADMINISTRADOR, null, RangoEtario.SIN_DATO);
            crearSiNoExiste(repo, encoder, "Cliente Demo", "cliente@rinconsur.cl", "cliente123",
                    RolUsuario.CLIENTE, TipoFlujo.COMPRA, RangoEtario.ADULTO_30_44);
        };
    }

    private void crearSiNoExiste(UsuarioRepository repo, PasswordEncoder encoder, String nombre, String email,
                                 String password, RolUsuario rol, TipoFlujo tipoCliente, RangoEtario rango) {
        if (repo.existsByEmail(email)) return;
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setEmail(email);
        u.setPassword(encoder.encode(password));
        u.setRol(rol);
        u.setTipoCliente(tipoCliente);
        u.setRangoEtario(rango);
        repo.save(u);
    }

    private Acceso acceso(String nombre, String ubicacion) {
        Acceso a = new Acceso();
        a.setNombreAcceso(nombre);
        a.setUbicacionDescripcion(ubicacion);
        return a;
    }
}
