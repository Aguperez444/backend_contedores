package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.EstadoSolicitud;
import com.tp.contenedores.domain.models.Provincia;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.ProvinciaMapper;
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

    @Column(name = "estado_solicitud_id", nullable = false)
    @Convert(converter = ProvinciaMapper.class)
    private EstadoSolicitud estadoSolicitud;

}
