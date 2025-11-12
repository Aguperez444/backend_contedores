package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class CambioEstadoContenedor {
    private Integer cambioEstadoContenedorId;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoContenedor estadoContenedor;
}
