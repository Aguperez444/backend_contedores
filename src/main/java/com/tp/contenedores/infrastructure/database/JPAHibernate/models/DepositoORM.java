package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "deposito")
@Inheritance(strategy = InheritanceType.JOINED)
public class DepositoORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deposito_id")
    private Integer depositoId;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "calle")
    private String calle;

    @Column(name = "altura")
    private String altura;

    @ManyToOne
    @JoinColumn(name = "ciudad_id", nullable = false)
    private CiudadORM ciudad;

    @Column(name = "costo_estadia")
    private double costoEstadia;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "geo_localizacion_id", nullable = false)
    private GeoLocalizacionORM localizacion;
}
