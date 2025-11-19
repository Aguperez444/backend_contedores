package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.EstadoTramoMapper;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cambio_estado_tramo")
public class CambioEstadoTramoORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cambio_estado_tramo_id")
    private Integer cambioEstadoTramoId;

    @Column(name = "fecha_inicio")
    private Date fechaInicio;

    @Column(name = "fecha_fin")
    private Date fechaFin;

    @Column(name = "estado_tramo_id", nullable = false)
    @Convert(converter = EstadoTramoMapper.class)
    private EstadoTramo estadoTramo;
}
