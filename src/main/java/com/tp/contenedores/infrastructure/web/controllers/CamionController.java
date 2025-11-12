package com.tp.contenedores.infrastructure.web.controllers;


import com.tp.contenedores.application.useCases.CreateCamion;
import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateCamionRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/camion")
public class CamionController {
    private final CreateCamion createCamion;


    public CamionController(CreateCamion cc) {
        this.createCamion = cc;
    }

    @PostMapping() // POST http://localhost:3000/api/camion
    public Camion createNew(@RequestBody CreateCamionRequest request) {

        return this.createCamion.execute(
                request.getTipoCamionId(),
                request.getPatente(),
                request.getCapacidad_max_peso_ton(),
                request.getCapacidad_max_vol_lts(),
                request.getConsumo_combustible_por_km_lts(),
                request.getCosto_base_km(),
                request.getDisponible(),
                request.getTransportistaId()
                );

    }
}
