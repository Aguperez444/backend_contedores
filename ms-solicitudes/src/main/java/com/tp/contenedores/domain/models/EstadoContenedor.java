package com.tp.contenedores.domain.models;

import com.tp.contenedores.domain.exceptions.EstadoContenedorNotFoundException;

import java.util.Objects;

public enum EstadoContenedor {
    Creado(1),
    EnViaje(2),
    EnDeposito(3),
    Entregado(4);

    private final Integer id;

    EstadoContenedor(int id) {this.id = id;}

    public int getId() {return id;}

    public static EstadoContenedor fromId(Integer id) {
        if (id == null) return null;
        for (EstadoContenedor p : values()) if (Objects.equals(p.id, id)) return p;
        throw new EstadoContenedorNotFoundException(id);
    }
}
