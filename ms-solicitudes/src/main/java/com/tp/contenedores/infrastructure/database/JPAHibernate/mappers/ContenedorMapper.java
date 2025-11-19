package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.ContenedorORM;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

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
                        .collect(Collectors.toCollection(ArrayList::new))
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
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }
}
