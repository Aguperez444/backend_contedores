package com.tp.contenedores.domain.models;

import lombok.Data;

@Data
public class Ciudad {
    private Integer ciudadId;
    private String nombre;
    private String codigoPostal;
    private Provincia provincia;
}
