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
                RutaMapper.toDomain(tramoORM.getRuta()),
                tramoORM.getOrden(),
                TipoTramoMapper.toDomain(tramoORM.getTipoTramo()),
                EstadoTramoMapper.toDomain(tramoORM.getEstadoTramo()),
                DepositoMapper.toDomain(tramoORM.getDepositoOrigen()),
                DepositoMapper.toDomain(tramoORM.getDepositoDestino()),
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
                RutaMapper.toORM(tramo.getRuta()),
                tramo.getOrden(),
                TipoTramoMapper.toORM(tramo.getTipoTramo()),
                EstadoTramoMapper.toORM(tramo.getEstadoTramo()),
                DepositoMapper.toORM(tramo.getDepositoOrigen()),
                DepositoMapper.toORM(tramo.getDepositoDestino()),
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
