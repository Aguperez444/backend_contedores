package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.CreateTipoCamion;
import com.tp.contenedores.application.useCases.QueryTipoCamion;
import com.tp.contenedores.domain.models.TipoCamion;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateTipoCamionRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipo_camion")
public class TipoCamionController {
    private final CreateTipoCamion createTipoCamion;
    private final QueryTipoCamion queryTipoCamion;

    public TipoCamionController(CreateTipoCamion ctc, QueryTipoCamion qtc) {
        this.createTipoCamion = ctc;
        this.queryTipoCamion = qtc;
    }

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
