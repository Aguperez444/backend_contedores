package com.tp.contenedores.domain.models;

import com.tp.contenedores.domain.exceptions.ProvinciaNotFoundException;

import java.util.Objects;

public enum Provincia {
    Cordoba(1),
    mendoza(2),
    Buenos_Aires(3),
    Ciudad_Autonoma_Buenos_Aires(4),
    Catamarca(5),
    Chaco(6),
    Chubut(7),
    Corrientes(8),
    Entre_Rios(9),
    Formosa(10),
    Jujuy(11),
    La_Pampa(12),
    La_Rioja(13),
    Misiones(14),
    Neuquen(15),
    Rio_Negro(16),
    Salta(17),
    San_Juan(18),
    San_Luis(19),
    Santa_Cruz(20),
    Santa_Fe(21),
    Santiago_del_Estero(22),
    Tierra_del_Fuego(23),
    Tucuman(24);

    private final Integer id;

    Provincia(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static Provincia fromId(Integer id) {
        if (id == null) return null;
        for (Provincia p : values()) if (Objects.equals(p.id, id)) return p;
        throw new ProvinciaNotFoundException(id);
    }
}
