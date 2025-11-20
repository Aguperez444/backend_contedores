package com.tp.contenedores.domain.exceptions;

public class CamionNotFoundException extends NotFoundException{
    public CamionNotFoundException(Integer id) {
        super("Camion con id " + id + " no encontrado");
    }
}
