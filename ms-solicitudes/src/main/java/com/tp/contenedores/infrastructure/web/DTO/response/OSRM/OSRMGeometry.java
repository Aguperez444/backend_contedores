package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

import java.util.List;

@Data
public class OSRMGeometry {
    private String type;
    private List<List<Double>> coordinates;
}
