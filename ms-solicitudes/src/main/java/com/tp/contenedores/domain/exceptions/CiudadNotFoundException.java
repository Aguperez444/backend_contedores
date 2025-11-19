package com.tp.contenedores.domain.exceptions;

public class CiudadNotFoundException extends NotFoundException {
    public CiudadNotFoundException(Integer id) {
        super("Ciudad con id " + id + " no encontrado");
    }
}

