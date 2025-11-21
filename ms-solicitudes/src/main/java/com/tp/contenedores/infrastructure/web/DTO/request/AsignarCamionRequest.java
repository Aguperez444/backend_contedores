package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.Data;

@Data
public class AsignarCamionRequest {
    private Integer tramoId;
    private Integer camionId;
    private Integer solicitudId;
}

