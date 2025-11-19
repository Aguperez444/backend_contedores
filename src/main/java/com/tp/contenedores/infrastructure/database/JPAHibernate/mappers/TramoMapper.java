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
                TarifaBaseMapper.toDomain(tramoORM.getTarifa()),
                tramoORM.getFechaHoraInicioEstimada(),
                tramoORM.getFechaHoraFinEstimada(),
                tramoORM.getFechaHoraInicioReal(),
                tramoORM.getFechaHoraFinReal(),
                CamionMapper.toDomain(tramoORM.getCamion())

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
                TarifaBaseMapper.toORM(tramo.getTarifa()),
                tramo.getFechaHoraInicioEstimada(),
                tramo.getFechaHoraFinEstimada(),
                tramo.getFechaHoraInicioReal(),
                tramo.getFechaHoraFinReal(),
                CamionMapper.toORM(tramo.getCamion())
        );

    }
}
