package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.RutaORM;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

public class RutaMapper {

    private RutaMapper() {
    }

    public static Ruta toDomain(RutaORM rutaORM){
        Objects.requireNonNull(rutaORM, "RutaORM es null");
        return new Ruta(
                rutaORM.getRutaId(),
                rutaORM.getCantidadTramos(),
                rutaORM.getCantidadDepositos(),
                GeoLocalizacionMapper.toDomain(rutaORM.getLocalizacionOrigen()),
                rutaORM.getCalleOrigen(),
                rutaORM.getAlturaOrigen(),
                CiudadMapper.toDomain(rutaORM.getCiudadOrigen()),
                GeoLocalizacionMapper.toDomain(rutaORM.getLocalizacionOrigen()),
                rutaORM.getCalleDestino(),
                rutaORM.getAlturaDestino(),
                CiudadMapper.toDomain(rutaORM.getCiudadDestino()),
                rutaORM.getTramos().stream()
                        .map(TramoMapper::toDomain)
                        .collect(Collectors.toCollection(ArrayList::new)),
                rutaORM.getDistancia(),
                rutaORM.getTiempoEstimado(),
                rutaORM.getTiempoReal(),
                rutaORM.getCostoEstimado(),
                rutaORM.getCostoReal()
        );
    }

    public static RutaORM toORM(Ruta ruta){
        Objects.requireNonNull(ruta, "Ruta es null");
        return new RutaORM(
                ruta.getRutaId(),
                ruta.getCantidadTramos(),
                ruta.getCantidadDepositos(),
                GeoLocalizacionMapper.toORM(ruta.getLocalizacionOrigen()),
                ruta.getCalleOrigen(),
                ruta.getAlturaOrigen(),
                CiudadMapper.toORM(ruta.getCiudadOrigen()),
                GeoLocalizacionMapper.toORM(ruta.getLocalizacionOrigen()),
                ruta.getCalleDestino(),
                ruta.getAlturaDestino(),
                CiudadMapper.toORM(ruta.getCiudadDestino()),
                ruta.getTramos().stream()
                        .map(TramoMapper::toORM)
                        .collect(Collectors.toCollection(ArrayList::new)),
                ruta.getDistancia(),
                ruta.getTiempoEstimado(),
                ruta.getTiempoReal(),
                ruta.getCostoEstimado(),
                ruta.getCostoReal()
        );
    }

}
