package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.EstadoContenedorORM;

import java.util.Objects;

public class EstadoContenedorMapper {
    private EstadoContenedorMapper() {}

    public static EstadoContenedor toDomain(EstadoContenedorORM estadoContenedorORM) {
        Objects.requireNonNull(estadoContenedorORM, "EstadoContenedorORM es null");
        return new EstadoContenedor(
                estadoContenedorORM.getEstadoContenedorId(),
                estadoContenedorORM.getNombre()
        );
    }

    public static EstadoContenedorORM toORM(EstadoContenedor estadoContenedor) {
        Objects.requireNonNull(estadoContenedor, "EstadoContenedor es null");
        return new EstadoContenedorORM(
                estadoContenedor.getEstadoContenedorId(),
                estadoContenedor.getNombre()
        );
    }
}
