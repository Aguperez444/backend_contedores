package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.ContenedorORM;

import java.util.Objects;

public class ContenedorMapper {
    private ContenedorMapper() {}

    public static Contenedor toDomain(ContenedorORM contenedorORM) {
        Objects.requireNonNull(contenedorORM, "ContenedorORM es null");
        return new Contenedor(
                contenedorORM.getContenedorId(),
                contenedorORM.getPesoToneladas(),
                contenedorORM.getVolumenLts(),
                contenedorORM.getCambioEstadoContenedor().stream()
                        .map(CambioEstadoContenedorMapper::toDomain)
                        .toList()
        );
    }

    public static ContenedorORM toORM(Contenedor contenedor) {
        Objects.requireNonNull(contenedor, "Contenedor es null");
        return new ContenedorORM(
                contenedor.getContenedorId(),
                contenedor.getPesoToneladas(),
                contenedor.getVolumenLts(),
                contenedor.getCambioEstadoContenedor().stream()
                        .map(CambioEstadoContenedorMapper::toORM)
                        .toList()
        );
    }
}
