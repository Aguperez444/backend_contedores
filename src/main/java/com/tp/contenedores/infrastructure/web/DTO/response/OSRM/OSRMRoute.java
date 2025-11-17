package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

@Data
public class OSRMRoute {
    private double distance;
    private double duration;
    private OSRMGeometry geometry;

}

