package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoSolicitud;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.EstadoSolicitudORM;

import java.util.Objects;

public class EstadoSolicitudMapper {

    private EstadoSolicitudMapper(){}

    public static EstadoSolicitud toDomain(EstadoSolicitudORM estadoSolicitudORM){
        Objects.requireNonNull(estadoSolicitudORM, "EstadoSolicitudORM es null");
        return new EstadoSolicitud(
                estadoSolicitudORM.getEstadoSolicitudId(),
                estadoSolicitudORM.getNombre()
        );
    }

    public static EstadoSolicitudORM toORM(EstadoSolicitud estadoSolicitud){
        Objects.requireNonNull(estadoSolicitud, "EstadoSolicitud es null");
        return new EstadoSolicitudORM(
                estadoSolicitud.getEstadoSolicitudId(),
                estadoSolicitud.getNombre()
        );
    }
}
