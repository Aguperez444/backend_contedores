package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.CreateCiudad;
import com.tp.contenedores.application.useCases.QueryCiudades;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateCiudadRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/solicitudes/ciudad")
public class CiudadController {
    private final CreateCiudad createCiudad;
    private final QueryCiudades queryCiudades;

    @PostMapping() // POST http://localhost:3000/api/cliente
    public Ciudad createNew(@RequestBody CreateCiudadRequest request) {

        return this.createCiudad.execute(request.getNombre(), request.getCodigoPostal(), request.getProvinciaId());

    }

    @GetMapping()
    public List<Ciudad> getAll(){
        return this.queryCiudades.getAll();
    }
}