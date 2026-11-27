package com.example.proyectoRetrofit.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter @Setter @NoArgsConstructor
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 150)
    private String email;

    /** Se guarda con hash BCrypt, nunca en texto plano. */
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RolUsuario rol;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TipoFlujo tipoCliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RangoEtario rangoEtario = RangoEtario.SIN_DATO;

    private String fotoPerfilUri;


}
