package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GeoLocalizacion {
    private Integer geoLocalizacionId;
    private Double latitud;
    private Double longitud;
}
