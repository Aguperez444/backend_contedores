package com.tp.contenedores.domain.exceptions;

public class EstadoContenedorNotFoundException extends NotFoundException{
    public EstadoContenedorNotFoundException(Integer id) {
        super("Estado de Contenedor con id " + id + " no encontrado");
    }
}
