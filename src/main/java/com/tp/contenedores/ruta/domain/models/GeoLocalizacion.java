package com.tp.contenedores.ruta.domain.models;

import lombok.Data;

@Data
public class GeoLocalizacion {
    private Integer geoLocalizacionId;
    private Double latitud;
    private Double longitud;
}
