package com.tp.contenedores.ruta.domain.models;

import lombok.Data;

@Data
public class CambioEstadoTramo {
    private Integer cambioEstadoTramoId;
    private Integer fechaInicio;
    private Integer fechaFin;
    private EstadoTramo estadoTramo;
    private Tramo tramo;
}
