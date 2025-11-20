package com.tp.contenedores.infrastructure.web.DTO.request;

import com.tp.contenedores.domain.models.Ruta;
import lombok.Data;

@Data
public class AsignarRutaASolicitudRequest {
    private Integer solicitudId;
    private Ruta ruta;
}
