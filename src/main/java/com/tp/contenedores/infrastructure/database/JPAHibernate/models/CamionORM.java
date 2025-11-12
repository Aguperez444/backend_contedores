package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "camion")
@Inheritance(strategy = InheritanceType.JOINED)
public class CamionORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "camion_id")
    private Integer camionId;

    @ManyToOne
    @JoinColumn(name = "tipo_camion_id", nullable = false)
    private TipoCamionORM tipoCamion;

    @Column(name = "patente")
    private String patente;

    @Column(name = "capacidad_max_peso_toneladas")
    private Double capacidadMaxPesoToneladas;

    @Column(name = "capacidad_max_volumen_lts")
    private Double capacidadMaxVolumenLts;

    @Column(name = "consumo_combustible_km_lts")
    private Double consumoCombustiblePorKmLts;

    @Column(name = "costo_base_km")
    private Double costoBasePorKm;

    @Column(name = "disponible")
    private Boolean disponible;

    @OneToOne()
    @JoinColumn(name = "transportista_id", nullable = false)
    private TransportistaORM transportista;
}
