package com.tp.contenedores.ruta.domain.models;

import lombok.Data;

@Data
public class Tramo {
    private Integer tramoId;
    private Ruta ruta;
    private Integer orden; //todo chequear que carajo es orden en la tabla
    private TipoTramo tipoTramo;
    private EstadoTramo estadoTramo;
    private Integer origenId;
    private Integer destinoId;
    private Double costoEstimado;
    private Double costoReal;
    private Integer TarifaId;
    private Integer fechaHoraInicioEstimada;
    private Integer fechaHoraFinEstimada;
    private Integer fechaHoraInicioReal;
    private Integer fechaHoraFinReal;
    private Integer camionId;
}
