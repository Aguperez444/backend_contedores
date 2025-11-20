package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.RutaORM;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.SolicitudORM;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

public class SolicitudMapper {

    private SolicitudMapper(){}

    public static Solicitud toDomain(SolicitudORM solicitudORM){
        Objects.requireNonNull(solicitudORM, "SolicitudORM es null");
        Ruta ruta = null;
        if (solicitudORM.getRuta() != null) {
            ruta = RutaMapper.toDomain(solicitudORM.getRuta());
        }
        return new Solicitud(
                solicitudORM.getSolicitudId(),
                ContenedorMapper.toDomain(solicitudORM.getContenedor()),
                ClienteMapper.toDomain(solicitudORM.getCliente()),
                solicitudORM.getCambioEstadoSolicitud().stream()
                        .map(CambioEstadoSolicitudMapper::toDomain)
                        .collect(Collectors.toCollection(ArrayList::new)),
                GeoLocalizacionMapper.toDomain(solicitudORM.getGeoLocalizacionOrigen()),
                GeoLocalizacionMapper.toDomain(solicitudORM.getGeoLocalizacionDestino()),
                RutaMapper.toDomain(solicitudORM.getRuta()),
                solicitudORM.getCostoEstimado(),
                solicitudORM.getCostoReal(),
                solicitudORM.getTiempoEstimado(),
                solicitudORM.getTiempoReal()
        );
    }

    public static SolicitudORM toORM(Solicitud solicitud){
        Objects.requireNonNull(solicitud, "Solicitud es null");
        RutaORM rutaorm = null;
        if (solicitud.getRuta() != null) {
            rutaorm = RutaMapper.toORM(solicitud.getRuta());
        }
        return new SolicitudORM(
                solicitud.getSolicitudId(),
                ContenedorMapper.toORM(solicitud.getContenedor()),
                ClienteMapper.toORM(solicitud.getCliente()),
                solicitud.getCambioEstadoSolicitud().stream()
                        .map(CambioEstadoSolicitudMapper::toORM)
                        .collect(Collectors.toCollection(ArrayList::new)),
                GeoLocalizacionMapper.toORM(solicitud.getGeoLocalizacionOrigen()),
                GeoLocalizacionMapper.toORM(solicitud.getGeoLocalizacionDestino()),
                RutaMapper.toORM(solicitud.getRuta()),
                solicitud.getCostoEstimado(),
                solicitud.getCostoReal(),
                solicitud.getTiempoEstimado(),
                solicitud.getTiempoReal()
        );
    }
}
