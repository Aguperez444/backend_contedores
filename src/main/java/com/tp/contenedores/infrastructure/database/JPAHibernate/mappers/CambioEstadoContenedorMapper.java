package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CambioEstadoContenedorORM;

import java.util.Objects;

public class CambioEstadoContenedorMapper {

    private CambioEstadoContenedorMapper() {}

    public static CambioEstadoContenedor toDomain(CambioEstadoContenedorORM cambioEstadoContenedorORM) {
        Objects.requireNonNull(cambioEstadoContenedorORM, "CambioEstadoContenedorORM es null");
        return new CambioEstadoContenedor(
                cambioEstadoContenedorORM.getCambioEstadoContenedorId(),
                cambioEstadoContenedorORM.getFechaInicio(),
                cambioEstadoContenedorORM.getFechaFin(),
                EstadoContenedorMapper.toDomain(cambioEstadoContenedorORM.getEstadoContenedor())
        );
    }
    public static CambioEstadoContenedorORM toORM(CambioEstadoContenedor cambioEstadoContenedor) {
        Objects.requireNonNull(cambioEstadoContenedor, "CambioEstadoContenedor es null");
        return new CambioEstadoContenedorORM(
                cambioEstadoContenedor.getCambioEstadoContenedorId(),
                cambioEstadoContenedor.getFechaInicio(),
                cambioEstadoContenedor.getFechaFin(),
                EstadoContenedorMapper.toORM(cambioEstadoContenedor.getEstadoContenedor())
        );
    }
}
