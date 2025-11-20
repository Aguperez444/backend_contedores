package com.tp.contenedores.domain.exceptions;

public class TramoNotFoundException extends NotFoundException {
    public TramoNotFoundException(Integer id) {
        super("Tramo con id " + id + " no encontrado");
    }
}
