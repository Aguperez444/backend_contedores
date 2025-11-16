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
@Table(name = "cambio_estado_solicitud")
public class CambioEstadoSolicitudORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cambio_estado_solicitud_id")
    private Integer cambioEstadoSolicitudId;

    @Column(name = "fecha_inicio")
    private Date fechaInicio;

    @Column(name = "fecha_fin")
    private Date fechaFin;

    @JoinColumn(name = "estado_solicitud_id", nullable = false)
    private EstadoSolicitudORM estadoSolicitud;

}
