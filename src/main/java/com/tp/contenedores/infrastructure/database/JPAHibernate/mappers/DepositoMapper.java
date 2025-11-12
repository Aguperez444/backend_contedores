package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.DepositoORM;

import java.util.Objects;

public class DepositoMapper {
    private DepositoMapper() {}

    public static Deposito toDomain(DepositoORM depositoORM) {
        Objects.requireNonNull(depositoORM, "DepositoORM es null");
        return new Deposito(
                depositoORM.getDepositoId(),
                depositoORM.getNombre(),
                depositoORM.getCalle(),
                depositoORM.getAltura(),
                CiudadMapper.toDomain(depositoORM.getCiudad()),
                depositoORM.getCostoEstadia(),
                GeoLocalizacionMapper.toDomain(depositoORM.getLocalizacion())
        );
    }

    public static DepositoORM toORM(Deposito deposito) {
        Objects.requireNonNull(deposito, "Deposito es null");
        return new DepositoORM(
                deposito.getDepositoId(),
                deposito.getNombre(),
                deposito.getCalle(),
                deposito.getAltura(),
                CiudadMapper.toORM(deposito.getCiudad()),
                deposito.getCostoEstadia(),
                GeoLocalizacionMapper.toORM(deposito.getLocalizacion())
        );
    }
}
