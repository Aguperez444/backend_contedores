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

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "contenedor_id", nullable = false)
    private ContenedorORM contenedor;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteORM cliente;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "solicitud_id", nullable = false)
    private List<CambioEstadoSolicitudORM> cambioEstadoSolicitud;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "geo_localizacion_origen_id", nullable = false, unique = true)
    private GeoLocalizacionORM geoLocalizacionOrigen;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "geo_localizacion_destino_id", nullable = false, unique = true)
    private GeoLocalizacionORM geoLocalizacionDestino;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ruta_id")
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
