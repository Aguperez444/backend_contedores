package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Deposito {
    private Integer depositoId;
    private String nombre;
    private String calle;
    private String altura;
    private Ciudad ciudad;
    private Double costoEstadia;
    private GeoLocalizacion localizacion;
}
