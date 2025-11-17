package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.CambioEstadoSolicitud;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CambioEstadoSolicitudORM;


import java.util.Objects;

public class CambioEstadoSolicitudMapper {

    private CambioEstadoSolicitudMapper() {}

    public static CambioEstadoSolicitud toDomain(CambioEstadoSolicitudORM cambioEstadoSolicitudORM) {
        Objects.requireNonNull(cambioEstadoSolicitudORM, "CambioEstadoSolicitudORM es null");
        return new CambioEstadoSolicitud(
                cambioEstadoSolicitudORM.getCambioEstadoSolicitudId(),
                cambioEstadoSolicitudORM.getFechaInicio(),
                cambioEstadoSolicitudORM.getFechaFin(),
                EstadoSolicitudMapper.toDomain(cambioEstadoSolicitudORM.getEstadoSolicitud())
        );
    }

    public static CambioEstadoSolicitudORM toORM(CambioEstadoSolicitud cambioEstadoSolicitud){
        Objects.requireNonNull(cambioEstadoSolicitud, "CambioEstadoSolicitud es null");
        return new CambioEstadoSolicitudORM(
                cambioEstadoSolicitud.getCambioEstadoSolicitudId(),
                cambioEstadoSolicitud.getFechaInicio(),
                cambioEstadoSolicitud.getFechaFin(),
                EstadoSolicitudMapper.toORM(cambioEstadoSolicitud.getEstadoSolicitud())
        );
    }
}
