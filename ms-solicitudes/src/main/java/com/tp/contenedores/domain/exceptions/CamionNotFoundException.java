package com.tp.contenedores.domain.exceptions;

public class CamionNotFoundException extends NotFoundException {
    public CamionNotFoundException(Integer id) {
        super("camion con id " + id + " no encontrado");
    }
}
