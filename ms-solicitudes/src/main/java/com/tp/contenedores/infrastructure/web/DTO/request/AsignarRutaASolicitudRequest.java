package com.tp.contenedores.infrastructure.web.DTO.request;

import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.RutaDTO;
import lombok.Data;

@Data
public class AsignarRutaASolicitudRequest {
    private Integer solicitudId;
    private RutaDTO ruta;
}
