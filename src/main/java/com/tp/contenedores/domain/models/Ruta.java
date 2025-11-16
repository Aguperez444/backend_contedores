package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Ruta {
    private Integer rutaId;

    private GeoLocalizacion LocalizacionOrigen;
    private String calleOrigen;
    private Integer alturaOrigen;
    private Ciudad ciudadOrigen;

    private GeoLocalizacion LocalizacionDestino;
    private String calleDestino;
    private Integer alturaDestino;
    private Ciudad ciudadDestino;

    private List<Tramo> tramos;

    private double distancia;
    private double tiempoEstimado;
    private double tiempoReal;
    private double costoEstimado;
    private double costoReal;
}
