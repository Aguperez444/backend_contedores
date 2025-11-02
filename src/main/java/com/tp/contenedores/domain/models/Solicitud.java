package com.tp.contenedores.domain.models;

import java.util.List;

public class Solicitud {
    private Integer solicitudId;
    private Contenedor contenedor;
    private Cliente cliente;
    private List<CambioEstadoSolicitud> cambioEstadoSolicitud;
    private Ruta ruta;
    private double costoEstimado;
    private double costoReal;
    private String tiempoEstimado;
    private String tiempoReal;
}
