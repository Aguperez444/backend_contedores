package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "solicitud")
public class SolicitudORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "solicitud_id")
    private Integer solicitudId;

    @OneToOne
    @JoinColumn(name = "contenedor_id", nullable = false)
    private ContenedorORM contenedor;

    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteORM cliente;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "cambio_estado_solicitud_id", nullable = false)
    private List<CambioEstadoSolicitudORM> cambioEstadoSolicitud;

    @JoinColumn(name = "ruta_id", nullable = false)
    private RutaORM ruta;

    @Column(name = "costo_estimado")
    private double costoEstimado;

    @Column(name = "costo_real")
    private double costoReal;

    @Column(name = "tiempo_estimado")
    private String tiempoEstimado;

    @Column(name = "tiempo_real")
    private String tiempoReal;
}
