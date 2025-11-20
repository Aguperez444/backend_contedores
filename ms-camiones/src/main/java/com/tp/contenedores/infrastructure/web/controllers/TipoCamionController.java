package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.CreateTipoCamion;
import com.tp.contenedores.application.useCases.QueryTipoCamion;
import com.tp.contenedores.domain.models.TipoCamion;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateTipoCamionRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/camiones/tipo_camion")
public class TipoCamionController {
    private final CreateTipoCamion createTipoCamion;
    private final QueryTipoCamion queryTipoCamion;

    @PostMapping() // POST http://localhost:3000/api/tipo_camion
    public TipoCamion createNew(@RequestBody CreateTipoCamionRequest request) {

        return this.createTipoCamion.execute(request.getDescripcion(), request.getCapacidadMaxPesoToneladas(),
                             request.getCapacidadMaxVolumenLts(), request.getConsumoCombustiblePromedioLts());

    }

    @GetMapping() // GET http://localhost:3000/api/tipo_camion
    public List<TipoCamion> getAll(){
        return this.queryTipoCamion.getAll();
    }
}
