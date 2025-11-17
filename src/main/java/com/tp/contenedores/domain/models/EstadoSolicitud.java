package com.tp.contenedores.domain.models;

import java.util.Objects;


public enum EstadoSolicitud {
    Estado1(1),
    Estado2(2),
    Estado3(3);

    public final Integer id;

    EstadoSolicitud(int id) {
        this.id = id;
    }
    public int getId() {return id;}

    public static EstadoSolicitud fromId(Integer id) {
        if (id == null) return null;
        for (EstadoSolicitud e : values()) if (Objects.equals(e.id, id)) return e;
        throw new IllegalArgumentException("Estado de Tramo desconocido id=" + id);
    }

}
