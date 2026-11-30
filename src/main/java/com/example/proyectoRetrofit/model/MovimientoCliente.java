package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Bitácora de ingresos y salidas marcados por un cliente (igual que movimiento_cliente en Room). */
@Entity
@Table(name = "movimiento_cliente", indexes = @Index(columnList = "fechaHora"))
@Getter @Setter @NoArgsConstructor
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
    private Long fechaHora; // epoch millis, igual que en Android
}
