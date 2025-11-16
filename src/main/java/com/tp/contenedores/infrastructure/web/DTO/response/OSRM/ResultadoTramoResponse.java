package com.tp.contenedores.infrastructure.web.DTO.response.OSRM;

import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResultadoTramoResponse {
    private Tramo tramo;
    private double duracion;
    private double distancia;
}
