package com.tp.contenedores.domain.exceptions;

public class EstadoTramoNotFoundException extends NotFoundException{
    public EstadoTramoNotFoundException(Integer id) {
        super("Estado de Tramo con id " + id + " no encontrado");
    }
}
