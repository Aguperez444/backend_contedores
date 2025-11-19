package com.tp.contenedores.domain.exceptions;

public class ClienteNotFoundException extends NotFoundException {
    public ClienteNotFoundException(Integer id) {
        super("Cliente con id " + id + " no encontrado");
    }
}
