package com.tp.contenedores.domain.models;
import com.tp.contenedores.domain.exceptions.TipoTramoNotFoundException;

import java.util.Objects;


public enum TipoTramo {
    OrigenDestino(1),
    OrigenDeposito(2),
    DepositoDeposito(3),
    DepositoDestino(4);

    public final Integer id;
    TipoTramo(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static TipoTramo fromId(Integer id) {
        if (id == null) return null;
        for (TipoTramo p : values()) if (Objects.equals(p.id, id)) return p;
        throw new TipoTramoNotFoundException(id);
    }


}
