package com.tp.contenedores.domain.exceptions;

public class RutaNotFoundException extends NotFoundException {
    public RutaNotFoundException(Integer id) {
        super("Ruta con id " + id + " no encontrado");
    }
}
