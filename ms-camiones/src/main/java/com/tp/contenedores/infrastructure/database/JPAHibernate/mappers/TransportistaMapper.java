package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Transportista;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TransportistaORM;

import java.util.Objects;

public class TransportistaMapper {
    private TransportistaMapper() {}

    public static Transportista toDomain(TransportistaORM transportista) {
        Objects.requireNonNull(transportista, "TransportistaORM es null");
        return new Transportista(
                transportista.getTransportista_id(),
                transportista.getNombre(),
                transportista.getApellido(),
                transportista.getEmail(),
                transportista.getTelefono(),
                transportista.getUserId()
        );
    }

    public static TransportistaORM toORM(Transportista transportista) {
        Objects.requireNonNull(transportista, "Transportista es null");
        return new TransportistaORM(
                transportista.getTransportista_id(),
                transportista.getNombre(),
                transportista.getApellido(),
                transportista.getEmail(),
                transportista.getTelefono(),
                transportista.getUserId()
        );
    }
}
