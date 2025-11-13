package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.ConsultarEstadoContenedor;
import com.tp.contenedores.application.useCases.CreateContenedor;
import com.tp.contenedores.domain.models.Contenedor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/container")
public class ContainerController {

    private final ConsultarEstadoContenedor consultarEstadoContenedor ;
    private final CreateContenedor createContenedor;

    public ContainerController(ConsultarEstadoContenedor consultarEstadoContenedor, CreateContenedor createContenedor) {
        this.consultarEstadoContenedor = consultarEstadoContenedor;
        this.createContenedor = createContenedor;
    }

    @GetMapping("/state")
    public String getEstado(@RequestParam Integer contenedorid) {
        return consultarEstadoContenedor.getEstado(contenedorid);
    }

    @PostMapping("/new")
    public Contenedor createNewContenedor(@RequestParam double pesoToneladas,@RequestParam double volumenLts) {
        return createContenedor.createNewContenedor(pesoToneladas, volumenLts);
    }

}
