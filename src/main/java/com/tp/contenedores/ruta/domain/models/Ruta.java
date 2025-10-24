package com.tp.contenedores.ruta.domain.models;

import lombok.Data;

@Data
public class Ruta {
    private Integer rutaId;
    private Integer cantidadTramos;
    private Integer cantidadDepositos;
    private GeoLocalizacion LocalizacionDestino;
    private GeoLocalizacion LocalizacionOrigen;
    private String calleOrigen;
    private String calleDestino;
    private Integer alturaOrigen;
    private Integer alturaDestino;
    private Ciudad ciudadOrigen;
    private Ciudad ciudadDestino;
}
