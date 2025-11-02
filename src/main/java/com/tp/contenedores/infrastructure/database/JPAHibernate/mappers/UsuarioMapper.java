package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.Usuario;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.UsuarioORM;

import java.util.Objects;

public class UsuarioMapper {
    private UsuarioMapper() {}

    public static Usuario toDomain(UsuarioORM userOrm) {
        Objects.requireNonNull(userOrm, "userOrm es null");
        return new Usuario(
                userOrm.getUsuarioId(),
                userOrm.getNombreUsuario(),
                userOrm.getEmail(),
                userOrm.getRol(),
                userOrm.getPassword()
        );
    }

    public static UsuarioORM toORM(Usuario user) {
        return new UsuarioORM(
                user.getUsuarioId(),
                user.getNombreDeUsuario(),
                user.getEmail(),
                user.getRol(),
                user.getPassword()
        );
    }

}
