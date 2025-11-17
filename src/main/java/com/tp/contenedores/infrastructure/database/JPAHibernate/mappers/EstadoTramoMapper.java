package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.EstadoTramoORM;

import java.util.Objects;

public class EstadoTramoMapper {

    private EstadoTramoMapper() {}

    public static EstadoTramo toDomain(EstadoTramoORM estadoTramoORM){
        Objects.requireNonNull(estadoTramoORM, "EstadoTramoORM es null");
        return new EstadoTramo(
                estadoTramoORM.getEstadoTramoId(),
                estadoTramoORM.getNombre()
        );
    }

    public static EstadoTramoORM toORM(EstadoTramo estadoTramo){
        Objects.requireNonNull(estadoTramo, "EstadoTramo es null");
        return new EstadoTramoORM(
                estadoTramo.getEstadoTramoId(),
                estadoTramo.getNombre()
        );
    }
}
