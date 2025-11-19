package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tarifa_base")
public class TarifaBaseORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tarifa_id")
    private Integer tarifaBaseId;

    @Column(name = "costo_km")
    private Double costoKm;

    @Column(name = "costo_litro_combustible")
    private Double costoLitros;

    @OneToOne
    @JoinColumn(name = "tipo_camion_id", nullable = false)
    private TipoCamionORM tipoCamion;

    @Column(name = "costo_gestion_tramo")
    private Double costoGestionTramo;
}
