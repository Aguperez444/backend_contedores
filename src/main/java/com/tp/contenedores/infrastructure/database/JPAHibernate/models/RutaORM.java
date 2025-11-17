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
@Table(name = "ruta")
public class RutaORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ruta_id")
    private Integer rutaId;

    @Column(name = "cantidad_tramos")
    private Integer cantidadTramos;

    @Column(name = "cantidad_depositos")
    private Integer cantidadDepositos;

    @JoinColumn(name = "geo_localizacion_id", nullable = false)
    private GeoLocalizacionORM localizacionDestino;

    @JoinColumn(name = "geo_localizacion_id", nullable = false)
    private GeoLocalizacionORM localizacionOrigen;

    @Column(name = "calle_origen")
    private String calleOrigen;

    @Column(name = "calle_destino")
    private String calleDestino;

    @Column(name = "altura_origen")
    private Integer alturaOrigen;

    @Column(name = "altura_destino")
    private Integer alturaDestino;

    @JoinColumn(name = "ciudad_id", nullable = false)
    private CiudadORM ciudadOrigen;

    @JoinColumn(name = "ciudad_id", nullable = false)
    private CiudadORM ciudadDestino;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "tramo_id", nullable = false)
    private List<TramoORM> tramos;
}
