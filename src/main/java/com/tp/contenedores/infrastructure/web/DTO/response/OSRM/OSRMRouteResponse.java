package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

import java.util.List;
@Data
public class OSRMRouteResponse {
    private OSRMRoute route;
    private List<OSRMWaypoint> waypoints;
}
