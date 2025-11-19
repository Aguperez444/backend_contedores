package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Cliente;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.ClienteORM;

import java.util.Objects;

public class ClienteMapper {
    private ClienteMapper() {}

    public static Cliente toDomain(ClienteORM clientORM) {
        Objects.requireNonNull(clientORM, "ClientOrm es null");
        return new Cliente(
                clientORM.getClienteId(),
                clientORM.getNombre(),
                clientORM.getApellido(),
                clientORM.getEmail(),
                clientORM.getTelefono(),
                CiudadMapper.toDomain(clientORM.getCiudad()),
                clientORM.getCalle(),
                clientORM.getAltura(),
                clientORM.getUserId()
        );
    }

    public static ClienteORM toORM(Cliente cliente) {
        Objects.requireNonNull(cliente, "Cliente es null");
        return new ClienteORM(
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getApellido(),
                cliente.getEmail(),
                cliente.getTelefono(),
                CiudadMapper.toORM(cliente.getCiudad()),
                cliente.getCalle(),
                cliente.getAltura(),
                cliente.getUserId()
        );
    }
}
