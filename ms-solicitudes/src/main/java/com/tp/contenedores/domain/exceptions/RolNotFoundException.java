package com.tp.contenedores.domain.exceptions;

public class RolNotFoundException extends NotFoundException {
    public RolNotFoundException(Integer id) {
        super("Rol con id " + id + " no encontrado");
    }
}
