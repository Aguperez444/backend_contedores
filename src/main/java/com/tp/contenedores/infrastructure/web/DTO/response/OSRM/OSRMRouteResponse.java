package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import lombok.Data;

import java.util.List;
@Data
public class OSRMRouteResponse {
    private List<OSRMRoute> routes;
    private List<OSRMWaypoint> waypoints;

    public OSRMRoute getRoutes() {
        return (routes != null && !routes.isEmpty()) ? routes.getFirst() : null;
    }
}
