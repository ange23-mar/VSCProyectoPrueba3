package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accesos")
public class Acceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombreAcceso;

    @Column(nullable = false)
    private String ubicacionDescripcion;

    public Acceso() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombreAcceso() { return nombreAcceso; }
    public void setNombreAcceso(String nombreAcceso) { this.nombreAcceso = nombreAcceso; }

    public String getUbicacionDescripcion() { return ubicacionDescripcion; }
    public void setUbicacionDescripcion(String ubicacionDescripcion) { this.ubicacionDescripcion = ubicacionDescripcion; }
}