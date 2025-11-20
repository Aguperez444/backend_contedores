package com.tp.contenedores.infrastructure.web.controllers;


import com.tp.contenedores.application.useCases.CreateTarifaBase;
import com.tp.contenedores.application.useCases.QueryTarifaBase;
import com.tp.contenedores.application.useCases.UpdateTarifaBase;
import com.tp.contenedores.domain.models.TarifaBase;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateTarifaBaseRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.UpdateTarifaBaseRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/api/camiones/tarifa_base")
public class TarifaBaseController {
    private final CreateTarifaBase createTarifaBase;
    private final QueryTarifaBase queryTarifaBase;
    private final UpdateTarifaBase updateTarifaBase;

    @PostMapping() // POST http://localhost:8083/api/tarifa_base
    public TarifaBase createNew(@RequestBody CreateTarifaBaseRequest request) {

        return this.createTarifaBase.execute(request.getCostoKm(), request.getCostoLitros(),
                request.getTipoCamionId(), request.getCostoGestionTramo());

    }

    @GetMapping() // GET http://localhost:8083/api/tarifa_base
    public List<TarifaBase> getAll() {
        return this.queryTarifaBase.getAll();
    }


    @GetMapping("/{id}") // GET http://localhost:8083/api/tarifa_base
    public TarifaBase findById(@PathVariable Integer id) {
        return this.queryTarifaBase.findById(id);
    }


    @PatchMapping()
    public TarifaBase update(@RequestBody UpdateTarifaBaseRequest request) {
        return this.updateTarifaBase.execute(request.getTarifaBaseId(),request.getCostoKm(),
                request.getCostoLitros(), request.getCostoGestionTramo());
    }

    @GetMapping("/find/{pesoTon}/{volLts}")
    public TarifaBase findByParameters(@PathVariable Double pesoTon, @PathVariable Double volLts){
        return this.queryTarifaBase.findByParameters(volLts, pesoTon);
    }

}
