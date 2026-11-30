package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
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

    public Usuario() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public RolUsuario getRol() { return rol; }
    public void setRol(RolUsuario rol) { this.rol = rol; }

    public TipoFlujo getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(TipoFlujo tipoCliente) { this.tipoCliente = tipoCliente; }

    public RangoEtario getRangoEtario() { return rangoEtario; }
    public void setRangoEtario(RangoEtario rangoEtario) { this.rangoEtario = rangoEtario; }

    public String getFotoPerfilUri() { return fotoPerfilUri; }
    public void setFotoPerfilUri(String fotoPerfilUri) { this.fotoPerfilUri = fotoPerfilUri; }
}