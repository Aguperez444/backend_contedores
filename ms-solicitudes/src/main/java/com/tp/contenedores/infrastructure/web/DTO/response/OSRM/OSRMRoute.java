package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

@Data
public class OSRMRoute {
    private Double distance;
    private Double duration;
    private OSRMGeometry geometry;

}

