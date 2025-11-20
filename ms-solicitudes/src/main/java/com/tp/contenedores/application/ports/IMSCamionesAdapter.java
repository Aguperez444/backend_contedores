package com.tp.contenedores.application.ports;

import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;

public interface IMSCamionesAdapter {
    TarifaBaseResponse findTarifaBaseByParameters(Double pesoToneladas, Double volumenLts);
}
