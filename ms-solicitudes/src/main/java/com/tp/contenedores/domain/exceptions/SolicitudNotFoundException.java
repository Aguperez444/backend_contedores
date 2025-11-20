package com.tp.contenedores.domain.exceptions;

public class SolicitudNotFoundException extends NotFoundException {
    public SolicitudNotFoundException(Integer id) {
        super("Solicitud con id " + id + " no encontrada");
    }
}