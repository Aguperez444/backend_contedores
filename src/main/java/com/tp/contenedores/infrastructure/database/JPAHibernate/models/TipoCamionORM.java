package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tipo_camion")
@Inheritance(strategy = InheritanceType.JOINED)
public class TipoCamionORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tipo_camion_id")
    private Integer tipoCamionId;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "capacidad_max_peso_toneladas")
    private Double capacidadMaxPesoToneladas;

    @Column(name = "capacidad_max_volumen_lts")
    private Double capacidadMaxVolumenLts;

    @Column(name = "consumo_combustible_promedio_lts")
    private Double consumoCombustiblePromedioLts;
}
