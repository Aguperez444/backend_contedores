package com.tp.contenedores.application.ports;

import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;

public interface IOSRMAdapter {

    OSRMRouteResponse consultarRuta(String coordenadas);
}
