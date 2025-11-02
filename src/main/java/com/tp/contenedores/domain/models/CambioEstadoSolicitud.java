package com.tp.contenedores.domain.models;

import lombok.Data;

import java.util.Date;

@Data
public class CambioEstadoSolicitud {
    private Integer cambioEstadoSolicitudId;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoSolicitud estadoSolicitud;
}
