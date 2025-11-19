package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CiudadORM;


import java.util.Objects;

public class CiudadMapper {
    private CiudadMapper() {}

    public static Ciudad toDomain(CiudadORM ciudadORM) {
        Objects.requireNonNull(ciudadORM, "ciudadORM es null");
        return new Ciudad(
                ciudadORM.getCiudadId(),
                ciudadORM.getNombre(),
                ciudadORM.getCodigoPostal(),
                ciudadORM.getProvincia()
        );
    }

    public static CiudadORM toORM(Ciudad ciudad) {
        Objects.requireNonNull(ciudad, "ciudad es null");
        return new CiudadORM(
                ciudad.getCiudadId(),
                ciudad.getNombre(),
                ciudad.getCodigoPostal(),
                ciudad.getProvincia()
        );
    }

}

