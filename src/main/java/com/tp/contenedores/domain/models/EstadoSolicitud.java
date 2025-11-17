package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EstadoSolicitud {
    private Integer estadoSolicitudId;
    private String nombre;
}
