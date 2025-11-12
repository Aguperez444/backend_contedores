package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Ciudad {
    private Integer ciudadId;
    private String nombre;
    private String codigoPostal;
    private Provincia provincia;
}
