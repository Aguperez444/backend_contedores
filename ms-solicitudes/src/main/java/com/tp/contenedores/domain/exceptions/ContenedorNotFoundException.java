package com.tp.contenedores.domain.exceptions;

public class ContenedorNotFoundException extends NotFoundException {
    public ContenedorNotFoundException(Integer id) {
        super("Contenedor con id " + id + " no encontrado");
    }
}
