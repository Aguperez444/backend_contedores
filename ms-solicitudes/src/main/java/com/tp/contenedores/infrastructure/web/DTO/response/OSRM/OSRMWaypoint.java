package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

import java.util.List;

@Data
public class OSRMWaypoint {
    private String name;
    private List<Double> location;
    private double distance;
    private String hint;

}

