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
    private String calleOrigen;
    private Integer alturaOrigen;
    private Ciudad ciudadOrigen;
    private GeoLocalizacion LocalizacionOrigen;
    private GeoLocalizacion LocalizacionDestino;
    private String calleDestino;
    private Integer alturaDestino;
    private Ciudad ciudadDestino;
    private List<Tramo> tramos;
    private Double distancia;
    private Double tiempoEstimado;
    private Double tiempoReal;
    private Double costoEstimado;
    private Double costoReal;
}
