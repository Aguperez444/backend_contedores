package com.tp.contenedores.domain.exceptions;

public class NothingToUpdateException extends RuntimeException {
    public NothingToUpdateException() {
        super("No se envío ningún dato para actualizar");
    }
}
