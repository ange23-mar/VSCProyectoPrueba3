package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;

@Entity
@Table(name = "registro_flujo", indexes = @Index(columnList = "fechaHora"))
public class RegistroFlujo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acceso_id")
    private Acceso acceso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(nullable = false)
    private Long fechaHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoFlujo tipoFlujo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RangoEtario rangoEtario = RangoEtario.SIN_DATO;

    @Column(nullable = false)
    private Integer cantidad;

    private String fotoUri;

    public RegistroFlujo() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Acceso getAcceso() { return acceso; }
    public void setAcceso(Acceso acceso) { this.acceso = acceso; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Long getFechaHora() { return fechaHora; }
    public void setFechaHora(Long fechaHora) { this.fechaHora = fechaHora; }

    public TipoFlujo getTipoFlujo() { return tipoFlujo; }
    public void setTipoFlujo(TipoFlujo tipoFlujo) { this.tipoFlujo = tipoFlujo; }

    public RangoEtario getRangoEtario() { return rangoEtario; }
    public void setRangoEtario(RangoEtario rangoEtario) { this.rangoEtario = rangoEtario; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public String getFotoUri() { return fotoUri; }
    public void setFotoUri(String fotoUri) { this.fotoUri = fotoUri; }
}