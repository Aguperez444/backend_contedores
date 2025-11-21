package com.tp.contenedores.application.ports;

import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.CamionResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;

public interface IMSCamionesAdapter {
    TarifaBaseResponse findTarifaBaseByParameters(Double pesoToneladas, Double volumenLts);
    TarifaBaseResponse findTarifaBaseById(Integer id);
    CamionResponse findCamionById(Integer id);
    Boolean pasarCamionAOcupado(Integer camionId);
    Boolean pasarCamionADisponible(Integer camionId);
}
