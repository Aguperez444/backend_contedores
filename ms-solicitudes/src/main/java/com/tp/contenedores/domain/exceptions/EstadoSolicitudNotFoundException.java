package com.tp.contenedores.domain.exceptions;

public class EstadoSolicitudNotFoundException extends NotFoundException{
    public EstadoSolicitudNotFoundException(Integer id) {
        super("Estado de Solicitud con id " + id + " no encontrado");
    }
}
