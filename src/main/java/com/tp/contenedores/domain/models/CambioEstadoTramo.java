package com.tp.contenedores.domain.models;

import lombok.Data;

import java.util.Date;

@Data
public class CambioEstadoTramo {
    private Integer cambioEstadoTramoId;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoTramo estadoTramo;
}
