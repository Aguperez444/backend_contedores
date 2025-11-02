package com.tp.contenedores.domain.models;


import java.util.Objects;

public enum Provincia {
    Cordoba(1),
    mendoza(2),
    BuenosAires(3),
    CiudadAutonomaBuenosAires(4),
    Catamarca(5),
    Chaco(6),
    Chubut(7),
    Corrientes(8),
    EntreRios(9),
    Formosa(10),
    Jujuy(11),
    LaPampa(12),
    LaRioja(13),
    Misiones(14),
    Neuquen(15),
    RioNegro(16),
    Salta(17),
    SanJuan(18),
    SanLuis(19),
    SantaCruz(20),
    SantaFe(21),
    SantiagoDelEstero(22),
    TierraDelFuego(23),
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
        throw new IllegalArgumentException("Provincia desconocida id=" + id);
    }
}
