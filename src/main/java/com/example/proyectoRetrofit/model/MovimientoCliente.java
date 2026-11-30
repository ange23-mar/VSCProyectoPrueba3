package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;

/** Bitácora de ingresos y salidas marcados por un cliente (igual que movimiento_cliente en Room). */
@Entity
@Table(name = "movimiento_cliente", indexes = @Index(columnList = "fechaHora"))
public class MovimientoCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acceso_id")
    private Acceso acceso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMovimiento tipoMovimiento;

    /** "Solo transita" (TRANSITO) o "Compra" (COMPRA). */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoFlujo motivo;

    @Column(nullable = false)
    private Long fechaHora;

    public MovimientoCliente() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Acceso getAcceso() { return acceso; }
    public void setAcceso(Acceso acceso) { this.acceso = acceso; }

    public TipoMovimiento getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(TipoMovimiento tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }

    public TipoFlujo getMotivo() { return motivo; }
    public void setMotivo(TipoFlujo motivo) { this.motivo = motivo; }

    public Long getFechaHora() { return fechaHora; }
    public void setFechaHora(Long fechaHora) { this.fechaHora = fechaHora; }
}