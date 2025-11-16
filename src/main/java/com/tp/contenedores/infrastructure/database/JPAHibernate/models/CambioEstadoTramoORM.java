package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "camion")
public class CambioEstadoTramoORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cambio_estado_tramo_id")
    private Integer cambioEstadoTramoId;

    @Column(name = "fecha_inicio")
    private Date fechaInicio;

    @Column(name = "fecha_fin")
    private Date fechaFin;

    @JoinColumn(name = "estado_tramo_id", nullable = false)
    private EstadoTramoORM estadoTramo;
}
