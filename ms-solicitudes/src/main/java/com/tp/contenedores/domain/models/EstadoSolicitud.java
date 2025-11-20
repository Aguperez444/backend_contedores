package com.tp.contenedores.domain.models;

import com.tp.contenedores.domain.exceptions.EstadoSolicitudNotFoundException;

import java.util.Objects;


public enum EstadoSolicitud {
    borrador(1),
    programada(2),
    en_transito(3),
    entregada(4);

    public final Integer id;

    EstadoSolicitud(int id) {
        this.id = id;
    }
    public int getId() {return id;}

    public static EstadoSolicitud fromId(Integer id) {
        if (id == null) return null;
        for (EstadoSolicitud e : values()) if (Objects.equals(e.id, id)) return e;
        throw new EstadoSolicitudNotFoundException(id);
    }

}
