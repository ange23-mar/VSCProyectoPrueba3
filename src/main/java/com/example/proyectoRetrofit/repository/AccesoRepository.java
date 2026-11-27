package com.example.proyectoRetrofit.repository;

import com.example.proyectoRetrofit.model.Acceso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
//Esa línea crea el puente de comunicación directa con tu base de datos para la tabla Acceso
//extends JpaRepository<...>: Hereda de Spring Data JPA, lo que te regala de inmediato métodos listos para usar en tu Service .save .findall
//Acceso: Es la entidad (@Entity) o tabla de la base de datos que va a manipular.
//Integer: Es el tipo de dato de la llave primaria (@Id) de esa entidad.


public interface AccesoRepository extends JpaRepository<Acceso, Integer> {
    List<Acceso> findAllByOrderByNombreAccesoAsc();
}
