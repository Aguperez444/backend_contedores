package com.tp.contenedores.domain.models;

import com.tp.contenedores.infrastructure.database.JPAHibernate.models.GeoLocalizacionORM;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class Solicitud {
    private Integer solicitudId;
    private Contenedor contenedor;
    private Cliente cliente;
    private List<CambioEstadoSolicitud> cambioEstadoSolicitud;
    private GeoLocalizacion geoLocalizacionOrigen;
    private GeoLocalizacion geoLocalizacionDestino;
    private Ruta ruta;
    private Double costoEstimado;
    private Double costoReal;
    private String tiempoEstimado;
    private String tiempoReal;
}
