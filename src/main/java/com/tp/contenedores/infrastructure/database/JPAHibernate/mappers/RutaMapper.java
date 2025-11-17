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
                GeoLocalizacionMapper.toDomain(rutaORM.getLocalizacionDestino()),
                GeoLocalizacionMapper.toDomain(rutaORM.getLocalizacionOrigen()),
                rutaORM.getCalleOrigen(),
                rutaORM.getCalleDestino(),
                rutaORM.getAlturaOrigen(),
                rutaORM.getAlturaDestino(),
                CiudadMapper.toDomain(rutaORM.getCiudadOrigen()),
                CiudadMapper.toDomain(rutaORM.getCiudadDestino()),
                rutaORM.getTramos().stream()
                        .map(TramoMapper::toDomain)
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }

    public static RutaORM toORM(Ruta ruta){
        Objects.requireNonNull(ruta, "Ruta es null");
        return new RutaORM(
                ruta.getRutaId(),
                ruta.getCantidadTramos(),
                ruta.getCantidadDepositos(),
                GeoLocalizacionMapper.toORM(ruta.getLocalizacionDestino()),
                GeoLocalizacionMapper.toORM(ruta.getLocalizacionOrigen()),
                ruta.getCalleOrigen(),
                ruta.getCalleDestino(),
                ruta.getAlturaOrigen(),
                ruta.getAlturaDestino(),
                CiudadMapper.toORM(ruta.getCiudadOrigen()),
                CiudadMapper.toORM(ruta.getCiudadDestino()),
                ruta.getTramos().stream()
                        .map(TramoMapper::toORM)
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }

}
