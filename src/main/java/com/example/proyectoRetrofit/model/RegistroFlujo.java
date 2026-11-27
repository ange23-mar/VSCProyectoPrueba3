package com.example.proyectoRetrofit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//name = "registro_flujo": Fuerza a que la tabla en MySQL/PostgreSQL se llame exactamente
//@Index(columnList = "fechaHora"): Crea un índice sobre la columna fechaHora
//Esto hace que las búsquedas, filtros por fecha o el ordenamiento en tu Dashboard sean mucho más rápidos cuando tengas miles de registros
//@Entity (JPA): Le indica a Spring Boot y a Hibernate que esa clase Java representa una tabla en tu base de datos y que cada objeto creado a partir de ella será una fila (un registro).
//@Getter y @Setter: Crean todos los métodos get...() y set...() para cada atributo de la clase sin que tengas que escribirlos a mano.
//@NoArgsConstructor: Genera un constructor vacío el cual es obligatorio para que JPA pueda leer filas de la base de datos y reconstruir los objetos Java automáticamente.

@Entity
@Table(name = "registro_flujo", indexes = @Index(columnList = "fechaHora"))
@Getter @Setter @NoArgsConstructor
public class RegistroFlujo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación como la ForeignKey de Room (onDelete = CASCADE se maneja en el service/BD)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "acceso_id")
    private Acceso acceso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario; // null = dato ficticio / no generado por un cliente

    @Column(nullable = false)
    private Long fechaHora; // epoch millis, igual que en Android

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoFlujo tipoFlujo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RangoEtario rangoEtario = RangoEtario.SIN_DATO;

    @Column(nullable = false)
    private Integer cantidad;

    private String fotoUri;
}
