package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.TipoTramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TipoTramoORM;

import java.util.Objects;

public class TipoTramoMapper {

    private TipoTramoMapper(){}

    public static TipoTramo toDomain(TipoTramoORM tipoTramoORM){
        Objects.requireNonNull(tipoTramoORM, "TipoTramo es null");
        return new TipoTramo(
                tipoTramoORM.getTipoTramoId(),
                tipoTramoORM.getNombre()
        );
    }

    public static TipoTramoORM toORM(TipoTramo tipoTramo){
        Objects.requireNonNull(tipoTramo, "TipoTramo es null");
        return new TipoTramoORM(
                tipoTramo.getTipoTramoId(),
                tipoTramo.getNombre()
        );
    }
}
