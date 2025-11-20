package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Tramo {
    private Integer tramoId;
    private Integer orden;
    private TipoTramo tipoTramo;
    private EstadoTramo estadoTramo;
    private GeoLocalizacion origen;
    private GeoLocalizacion destino;
    private Double costoEstimado;
    private Double costoReal;
    private Integer tarifaId;
    private Date fechaHoraInicioEstimada;
    private Date fechaHoraFinEstimada;
    private Date fechaHoraInicioReal;
    private Date fechaHoraFinReal;
    private Integer camionId;
    private Deposito depositoOrigen;
    private Deposito depositoDestino;
}
