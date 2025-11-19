package com.tp.contenedores.domain.exceptions;

public class TipoCamionNotFoundException extends NotFoundException {
    public TipoCamionNotFoundException(Integer id) {
        super("Tipo de camión con id " + id + " no encontrado");
    }
}
