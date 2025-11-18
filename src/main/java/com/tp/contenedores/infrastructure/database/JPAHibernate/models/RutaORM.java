package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.Ciudad;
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
@Inheritance(strategy = InheritanceType.JOINED)
public class RutaORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ruta_id")
    private Integer id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "geo_localizacion_origen_id", nullable = false)
    private GeoLocalizacionORM origen;

    @Column(name = "calle_origen")
    private String calleOrigen;
    @Column(name = "altura_origen")
    private String alturaOrigen;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ciudad_origen_id", nullable = false)
    private CiudadORM ciudadOrigen;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "geo_localizacion_destino_id", nullable = false)
    private GeoLocalizacionORM destino;

    @Column(name = "calle_destino")
    private String calleDestino;
    @Column(name = "altura_destino")
    private String alturaDestino;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ciudad_destino_id", nullable = false)
    private CiudadORM ciudadDestino;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "ruta_id", nullable = false)
    private List<TramoORM> tramos;

    @Column(name = "distancia")
    private double distancia;
    @Column(name = "tiempo_estimado")
    private double tiempoEstimado;
    @Column(name = "tiempo_real")
    private double tiempoReal;
    @Column(name = "costo_estimado")
    private double costoEstimado;
    @Column(name = "costo_real")
    private double costoReal;
}
