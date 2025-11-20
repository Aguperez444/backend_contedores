package com.tp.contenedores.domain.exceptions;

public class ProvinciaNotFoundException extends NotFoundException{
    public ProvinciaNotFoundException(Integer id) {
        super("Provincia con id " + id + " no encontrado");
    }
}
