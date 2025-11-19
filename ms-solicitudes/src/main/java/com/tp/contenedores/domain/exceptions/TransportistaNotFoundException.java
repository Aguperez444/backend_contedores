package com.tp.contenedores.domain.exceptions;

public class TransportistaNotFoundException extends NotFoundException {
    public TransportistaNotFoundException(Integer id) {
        super("Transportista con id " + id + " no encontrado");
    }
}
