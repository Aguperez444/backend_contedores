package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.TarifaBase;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TarifaBaseORM;

import java.util.Objects;

public class TarifaBaseMapper {
    private TarifaBaseMapper() {}

    public static TarifaBase toDomain(TarifaBaseORM tarifaBaseORM) {
        Objects.requireNonNull(tarifaBaseORM, "tarifaBaseORM es null");
        return new TarifaBase(
                tarifaBaseORM.getTarifaBaseId(),
                tarifaBaseORM.getCostoKm(),
                tarifaBaseORM.getCostoLitros(),
                TipoCamionMapper.toDomain(tarifaBaseORM.getTipoCamion()),
                tarifaBaseORM.getCostoGestionTramo()
        );
    }

    public static TarifaBaseORM toORM(TarifaBase tarifaBase) {
        Objects.requireNonNull(tarifaBase, "tarifaBase es null");
        return new TarifaBaseORM(
                tarifaBase.getTarifaBaseId(),
                tarifaBase.getCostoKm(),
                tarifaBase.getCostoLitros(),
                TipoCamionMapper.toORM(tarifaBase.getTipoCamion()),
                tarifaBase.getCostoGestionTramo()
        );
    }
}
