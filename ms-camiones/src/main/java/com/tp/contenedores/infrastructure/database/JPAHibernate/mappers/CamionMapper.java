package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CamionORM;

import java.util.Objects;

public class CamionMapper {
    private CamionMapper() {}

    public static Camion toDomain(CamionORM camion) {
        Objects.requireNonNull(camion, "CamionORM es null");

        return new Camion(
                camion.getCamionId(),
                TipoCamionMapper.toDomain(camion.getTipoCamion()),
                camion.getPatente(),
                camion.getCapacidadMaxPesoToneladas(),
                camion.getCapacidadMaxVolumenLts(),
                camion.getConsumoCombustiblePorKmLts(),
                camion.getCostoBasePorKm(),
                camion.getDisponible(),
                TransportistaMapper.toDomain(camion.getTransportista())
        );
    }

    public static CamionORM toORM(Camion camion) {
        Objects.requireNonNull(camion, "Camion es null");

        return new CamionORM(
                camion.getCamionId(),
                TipoCamionMapper.toORM(camion.getTipoCamion()),
                camion.getPatente(),
                camion.getCapacidadMaxPesoToneladas(),
                camion.getCapacidadMaxVolumenLts(),
                camion.getConsumoCombustiblePorKmLts(),
                camion.getCostoBasePorKm(),
                camion.getDisponible(),
                TransportistaMapper.toORM(camion.getTransportista())
        );
    }

}
