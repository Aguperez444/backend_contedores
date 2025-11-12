package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.CreateCiudad;
import com.tp.contenedores.application.useCases.QueryCiudades;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateCiudadRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/ciudad")
public class CiudadController {
    private final CreateCiudad createCiudad;
    private final QueryCiudades queryCiudades;

    public CiudadController(CreateCiudad createCiudad, QueryCiudades queryCiudades) {
        this.createCiudad = createCiudad;
        this.queryCiudades = queryCiudades;
    }

    @PostMapping() // POST http://localhost:3000/api/cliente
    public Ciudad createNew(@RequestBody CreateCiudadRequest request) {

        return this.createCiudad.execute(request.getNombre(), request.getCodigoPostal(), request.getProvinciaId());

    }

    @GetMapping()
    public List<Ciudad> getAll(){
        return this.queryCiudades.getAll();
    }
}