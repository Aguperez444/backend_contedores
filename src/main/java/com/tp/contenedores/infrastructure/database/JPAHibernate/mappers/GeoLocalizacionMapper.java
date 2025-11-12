package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.GeoLocalizacion;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.GeoLocalizacionORM;

import java.util.Objects;

public class GeoLocalizacionMapper {
    private GeoLocalizacionMapper() {}

    public static GeoLocalizacion toDomain(GeoLocalizacionORM geoLocalizacionORM) {
        Objects.requireNonNull(geoLocalizacionORM, "GeoLocalizacionORM es null");
        return new GeoLocalizacion(
                geoLocalizacionORM.getGeoLocalizacionId(),
                geoLocalizacionORM.getLatitud(),
                geoLocalizacionORM.getLongitud()
        );
    }

    public static GeoLocalizacionORM toORM(GeoLocalizacion geoLocalizacion) {
        Objects.requireNonNull(geoLocalizacion, "GeoLocalizacion es null");
        return new GeoLocalizacionORM(
                geoLocalizacion.getGeoLocalizacionId(),
                geoLocalizacion.getLatitud(),
                geoLocalizacion.getLongitud()
        );
    }
}
