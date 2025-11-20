package com.tp.contenedores.infrastructure.web.DTO.request.Ruta;

import lombok.Data;

import java.util.Date;

@Data
public class TramoDTO {
    private Integer orden;
    private String tipoTramo;
    private String estadoTramo;

    private GeoLocalizacionDTO origen;
    private GeoLocalizacionDTO destino;

    private Double costoEstimado;
    private Double costoReal;

    private Integer tarifaId;

    private Date fechaHoraInicioEstimada;
    private Date fechaHoraFinEstimada;
    private DepositoDTO depositoOrigen;
    private DepositoDTO depositoDestino;

}

