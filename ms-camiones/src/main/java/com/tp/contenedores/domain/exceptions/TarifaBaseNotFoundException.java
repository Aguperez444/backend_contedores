package com.tp.contenedores.domain.exceptions;

public class TarifaBaseNotFoundException extends NotFoundException {
    public TarifaBaseNotFoundException(Integer id) {
        super("Tarifa Base con id " + id + " no encontrado");
    }
}

