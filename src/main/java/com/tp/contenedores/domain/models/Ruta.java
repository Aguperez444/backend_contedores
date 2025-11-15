package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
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
    private List<Tramo> tramos;
}
