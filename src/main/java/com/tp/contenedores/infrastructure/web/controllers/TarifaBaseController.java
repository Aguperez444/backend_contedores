package com.tp.contenedores.infrastructure.web.controllers;


import com.tp.contenedores.application.useCases.CreateTarifaBase;
import com.tp.contenedores.application.useCases.QueryTarifaBase;
import com.tp.contenedores.domain.models.TarifaBase;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateTarifaBaseRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/tarifa_base")
public class TarifaBaseController {
    private final CreateTarifaBase createTarifaBase;
    private final QueryTarifaBase queryTarifaBase;

    public TarifaBaseController(CreateTarifaBase ctb, QueryTarifaBase qtb) {
        this.createTarifaBase = ctb;
        this.queryTarifaBase = qtb;
    }

    @PostMapping() // POST http://localhost:3000/api/tarifa_base
    public TarifaBase createNew(@RequestBody CreateTarifaBaseRequest request) {

        return this.createTarifaBase.execute(request.getCostoKm(), request.getCostoLitros(),
                request.getTipoCamionId(), request.getCostoGestionTramo());

    }

    @GetMapping() // GET http://localhost:3000/api/tarifa_base
    public List<TarifaBase> getAll() {
        return this.queryTarifaBase.getAll();
    }

    @GetMapping("/{id}") // GET http://localhost:3000/api/tarifa_base
    public TarifaBase findById(@PathVariable Integer id) {
        return this.queryTarifaBase.findById(id);
    }
}
