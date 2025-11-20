package com.tp.contenedores.infrastructure.web.DTO.request.Ruta;

import lombok.Data;

import java.util.Date;

@Data
public class TramoDTO {
    private Integer orden;
    private String tipoTramo;          // podés usar String o un enum según tu dominio
    private String estadoTramo;

    private GeoLocalizacionDTO localizacionOrigen;
    private GeoLocalizacionDTO localizacionDestino;

    private Double costoEstimado;
    private Double costoReal;

    private Integer tarifaId;

    private Date fechaHoraInicioEstimada;
    private Date fechaHoraFinEstimada;

}

