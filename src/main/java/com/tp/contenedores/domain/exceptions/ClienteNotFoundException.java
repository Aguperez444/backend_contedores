package com.tp.contenedores.domain.exceptions;

public class ClienteNotFoundException extends RuntimeException {
    public ClienteNotFoundException(Integer id) {
        super("Cliente con id " + id + " no encontrado");
    }
}
