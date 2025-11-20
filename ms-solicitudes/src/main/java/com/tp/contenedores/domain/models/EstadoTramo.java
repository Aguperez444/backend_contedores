package com.tp.contenedores.domain.models;

import com.tp.contenedores.domain.exceptions.EstadoTramoNotFoundException;

import java.util.Objects;

public enum EstadoTramo {
    Pendiente(1),
    EnViaje(2),
    Realizado(3);

    public final Integer id;

    EstadoTramo(int id) {
        this.id = id;
    }
    public int getId() {return id;}

    public static EstadoTramo fromId(Integer id) {
        if (id == null) return null;
        for (EstadoTramo p : values()){
            if (Objects.equals(p.id, id)){
                return p;
            }
        }
        throw new EstadoTramoNotFoundException(id);
    }

}
