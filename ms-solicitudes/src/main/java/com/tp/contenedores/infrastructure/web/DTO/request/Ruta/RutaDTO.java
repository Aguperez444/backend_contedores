package com.tp.contenedores.infrastructure.web.DTO.request.Ruta;

import lombok.Data;

import java.util.List;

@Data
public class RutaDTO {
    private Integer cantidadTramos;
    private Integer cantidadDepositos;
    private GeoLocalizacionDTO localizacionOrigen;
    private String calleOrigen;
    private String alturaOrigen;
    private CiudadDTO ciudadOrigen;

    private GeoLocalizacionDTO localizacionDestino;
    private String calleDestino;
    private String alturaDestino;
    private CiudadDTO ciudadDestino;

    private List<TramoDTO> tramos;

    private Double distancia;
    private Double tiempoEstimado;
    private Double costoEstimado;
}
