package com.example.proyectoRetrofit.service;

import com.example.proyectoRetrofit.dto.*;
import com.example.proyectoRetrofit.exception.*;
import com.example.proyectoRetrofit.model.*;
import com.example.proyectoRetrofit.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock UsuarioRepository repo;
    // Encoder real: así probamos el hash de verdad
    PasswordEncoder encoder = new BCryptPasswordEncoder();
    UsuarioService service;

    private RegistroUsuarioRequest request() {
        return new RegistroUsuarioRequest("Ana", "ana@mail.com", "123456",
                RolUsuario.CLIENTE, TipoFlujo.COMPRA, RangoEtario.ADULTO_18_29, null);
    }

    private UsuarioService service() { return new UsuarioService(repo, encoder); }

    @Test
    void registrar_guardaPasswordHasheada() {
        when(repo.existsByEmail("ana@mail.com")).thenReturn(false);
        when(repo.save(any(Usuario.class))).thenAnswer(inv -> {
            Usuario u = inv.getArgument(0);
            u.setId(1);
            return u;
        });

        UsuarioResponse res = service().registrar(request());

        assertEquals(1, res.id());
        assertEquals("ana@mail.com", res.email());
        verify(repo).save(argThat(u -> !u.getPassword().equals("123456")
                && encoder.matches("123456", u.getPassword())));
    }

    @Test
    void registrar_emailDuplicado_lanzaExcepcion() {
        when(repo.existsByEmail("ana@mail.com")).thenReturn(true);
        assertThrows(RecursoDuplicadoException.class, () -> service().registrar(request()));
        verify(repo, never()).save(any());
    }

    @Test
    void login_correcto_devuelveUsuario() {
        Usuario u = new Usuario();
        u.setId(5); u.setNombre("Ana"); u.setEmail("ana@mail.com");
        u.setPassword(encoder.encode("123456")); u.setRol(RolUsuario.CLIENTE);
        when(repo.findByEmail("ana@mail.com")).thenReturn(Optional.of(u));

        UsuarioResponse res = service().login(new LoginRequest("ana@mail.com", "123456"));

        assertEquals(5, res.id());
    }

    @Test
    void login_passwordIncorrecta_lanzaExcepcion() {
        Usuario u = new Usuario();
        u.setEmail("ana@mail.com"); u.setPassword(encoder.encode("123456"));
        when(repo.findByEmail("ana@mail.com")).thenReturn(Optional.of(u));

        assertThrows(CredencialesInvalidasException.class,
                () -> service().login(new LoginRequest("ana@mail.com", "mala")));
    }

    @Test
    void login_emailInexistente_lanzaExcepcion() {
        when(repo.findByEmail("x@mail.com")).thenReturn(Optional.empty());
        assertThrows(CredencialesInvalidasException.class,
                () -> service().login(new LoginRequest("x@mail.com", "123456")));
    }

    @Test
    void obtener_inexistente_lanzaNoEncontrado() {
        when(repo.findById(99)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> service().obtener(99));
    }
}
