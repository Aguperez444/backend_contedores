package com.tp.contenedores.domain.models;

import com.tp.contenedores.domain.exceptions.RolNotFoundException;

import java.util.Objects;

public enum Rol {
    USER(1),
    ADMIN(2);

    private final Integer id;
    Rol(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static Rol fromId(Integer id) {
        if (id == null) return null;
        for (Rol r : values()) if (Objects.equals(r.id, id)) return r;
        throw new RolNotFoundException(id);
    }
}
