package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.Provincia;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.ProvinciaMapper;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ciudad")
@Inheritance(strategy = InheritanceType.JOINED)
public class CiudadORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ciudad_id")
    private Integer ciudadId;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "codigo_postal")
    private String codigoPostal;

    @Column(name = "provincia_id", nullable = false)
    @Convert(converter = ProvinciaMapper.class)
    private Provincia provincia;
}