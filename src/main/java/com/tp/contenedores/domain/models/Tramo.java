package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Tramo {
    private Integer tramoId;
    private Ruta ruta;
    private Integer orden; //todo chequear que carajo es orden en la tabla (creo que es si fue el 1er, 2do o 3r tramo de la ruta, pero ni idea)
    private TipoTramo tipoTramo;
    private EstadoTramo estadoTramo;
    private Deposito depositoOrigen;
    private Deposito depositoDestino;
    private Double costoEstimado;
    private Double costoReal;
    private TarifaBase tarifa;
    private Date fechaHoraInicioEstimada;
    private Date fechaHoraFinEstimada;
    private Date fechaHoraInicioReal;
    private Date fechaHoraFinReal;
    private Camion camion;
}
