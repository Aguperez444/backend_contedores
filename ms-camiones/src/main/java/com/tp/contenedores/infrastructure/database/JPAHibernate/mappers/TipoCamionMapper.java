package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.TipoCamion;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TipoCamionORM;

import java.util.Objects;

public class TipoCamionMapper {
    private TipoCamionMapper() {}

    public static TipoCamion toDomain(TipoCamionORM tipoCamion) {
        Objects.requireNonNull(tipoCamion, "tipoCamion es null");
        return new TipoCamion(
                tipoCamion.getTipoCamionId(),
                tipoCamion.getDescripcion(),
                tipoCamion.getCapacidadMaxPesoToneladas(),
                tipoCamion.getCapacidadMaxVolumenLts(),
                tipoCamion.getConsumoCombustiblePromedioLts()
        );
    }

    public static TipoCamionORM toORM(TipoCamion tipoCamion){
        Objects.requireNonNull(tipoCamion, "TipoCamion es null");
        return new TipoCamionORM(
                tipoCamion.getTipoCamionId(),
                tipoCamion.getDescripcion(),
                tipoCamion.getCapacidadMaxPesoToneladas(),
                tipoCamion.getCapacidadMaxVolumenLts(),
                tipoCamion.getConsumoCombustiblePromedioLts()
        );
    }
}
