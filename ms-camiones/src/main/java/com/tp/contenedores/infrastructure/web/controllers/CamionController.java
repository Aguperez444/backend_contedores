package com.tp.contenedores.infrastructure.web.controllers;


import com.tp.contenedores.application.useCases.CreateCamion;
import com.tp.contenedores.application.useCases.QueryCamion;
import com.tp.contenedores.application.useCases.UpdateCamion;
import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateCamionRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.UpdateCamionRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/camiones/camion")
public class CamionController {
    private final CreateCamion createCamion;
    private final QueryCamion queryCamion;
    private final UpdateCamion updateCamion;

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

    @PatchMapping()
    public Camion update(@RequestBody UpdateCamionRequest req){
        return  updateCamion.execute(req.getCamionId(), req.getTipoCamionId(),
                req.getCapacidad_max_peso_ton(), req.getCapacidad_max_vol_lts(),
                req.getConsumo_combustible_por_km_lts(), req.getCosto_base_km(),
                req.getDisponible(), req.getTransportistaId());
    }

    @GetMapping()
    public List<Camion> getAll(){return this.queryCamion.getAll();}

    @GetMapping("/{id}")
    public Camion findById(@PathVariable Integer id){return this.queryCamion.findById(id);}

    @GetMapping("exists/{id}")
    public boolean exists(@PathVariable Integer id){return this.queryCamion.findById(id) != null;}
}
