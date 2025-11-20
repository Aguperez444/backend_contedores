package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TramoORM;

import java.util.Objects;

public class TramoMapper {

    private TramoMapper() {}

    public static Tramo toDomain(TramoORM tramoORM){
        Objects.requireNonNull(tramoORM, "Tramo es null");
        return new Tramo(
                tramoORM.getTramoId(),
                tramoORM.getOrden(),
                tramoORM.getTipoTramo(),
                tramoORM.getEstadoTramo(),
                GeoLocalizacionMapper.toDomain(tramoORM.getLocalizacionOrigen()),
                GeoLocalizacionMapper.toDomain(tramoORM.getLocalizacionDestino()),
                tramoORM.getCostoEstimado(),
                tramoORM.getCostoReal(),
                tramoORM.getTarifaId(),
                tramoORM.getFechaHoraInicioEstimada(),
                tramoORM.getFechaHoraFinEstimada(),
                tramoORM.getFechaHoraInicioReal(),
                tramoORM.getFechaHoraFinReal(),
                tramoORM.getCamionId(),
                DepositoMapper.toDomain(tramoORM.getDepositoOrigen()),
                DepositoMapper.toDomain(tramoORM.getDepositoDestino())

        );
    }

    public static TramoORM toORM(Tramo tramo){
        Objects.requireNonNull(tramo, "Tramo es null");
        return new TramoORM(
                tramo.getTramoId(),
                tramo.getOrden(),
                tramo.getTipoTramo(),
                tramo.getEstadoTramo(),
                GeoLocalizacionMapper.toORM(tramo.getOrigen()),
                GeoLocalizacionMapper.toORM(tramo.getDestino()),
                tramo.getCostoEstimado(),
                tramo.getCostoReal(),
                tramo.getTarifaId(),
                tramo.getFechaHoraInicioEstimada(),
                tramo.getFechaHoraFinEstimada(),
                tramo.getFechaHoraInicioReal(),
                tramo.getFechaHoraFinReal(),
                tramo.getCamionId(),
                DepositoMapper.toORM(tramo.getDepositoOrigen()),
                DepositoMapper.toORM(tramo.getDepositoDestino())
        );

    }
}
