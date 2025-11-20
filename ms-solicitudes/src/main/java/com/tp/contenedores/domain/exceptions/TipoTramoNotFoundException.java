package com.tp.contenedores.domain.exceptions;

public class TipoTramoNotFoundException extends NotFoundException {
    public TipoTramoNotFoundException(Integer id) {
        super("Tipo de Tramo con id " + id + " no encontrado");
    }
}
