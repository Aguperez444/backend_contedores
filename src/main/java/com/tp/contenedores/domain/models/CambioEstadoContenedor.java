package com.tp.contenedores.domain.models;

import lombok.Data;

import java.util.Date;

@Data
public class CambioEstadoContenedor {
    private Integer cambioEstadoContenedorId;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoContenedor estadoContenedor;
}
