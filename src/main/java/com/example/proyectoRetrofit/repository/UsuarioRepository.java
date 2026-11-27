package com.example.proyectoRetrofit.repository;

import com.example.proyectoRetrofit.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
//Una interface es como un "contrato" o lista de tareas pendientes
//encargado de manejar la tabla Usuario en la base de datos.
//Al igual que en el anterior, hereda de JpaRepository<Usuario, Integer>
//   .save(), .findAll(), .deleteById()
//  Integer como el tipo de su ID  agrega dos consultas personalizadas Login y el Registro:
//Optional<Usuario> findByEmail(String email);
//Busca un usuario en la base de datos filtrando por su correo electrónico 
//  Se usa principalmente en el Login para traer los datos del usuario que intenta iniciar
// Optional<Usuario>?  el correo podría no existir en la base de datos.
// si no encuentra nada, permitiéndote hacer .orElseThrow(...) 
// en tu Service para lanzar un error limpio si el usuario no existe.
//boolean existsByEmail(String email) Revisa rápidamente si ya hay alguien registrado con ese correo 
//  devuelve true (sí existe) o false (no existe).
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}
