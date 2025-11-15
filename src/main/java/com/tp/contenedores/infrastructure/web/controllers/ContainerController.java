package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.ConsultarEstadoContenedor;
import com.tp.contenedores.application.useCases.CreateContenedor;
import com.tp.contenedores.application.useCases.DeleteContenedor;
import com.tp.contenedores.application.useCases.UpdateContenedor;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateContenedorRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.UpdateContenedorRequest;
import org.hibernate.sql.Update;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/container")
public class ContainerController {

    private final ConsultarEstadoContenedor consultarEstadoContenedor ;
    private final CreateContenedor createContenedor;
    private final UpdateContenedor updateContenedor;
    private final DeleteContenedor deleteContenedor;

    public ContainerController(ConsultarEstadoContenedor consultarEstadoContenedor, CreateContenedor createContenedor,
                               UpdateContenedor updateContenedor, DeleteContenedor deleteContenedor) {
        this.consultarEstadoContenedor = consultarEstadoContenedor;
        this.createContenedor = createContenedor;
        this.updateContenedor = updateContenedor;
        this.deleteContenedor = deleteContenedor;
    }

    @GetMapping("/state")
    public String getEstado(@RequestParam Integer contenedorid) {
        return consultarEstadoContenedor.getEstado(contenedorid);
    }

    @PostMapping
    public Contenedor createNewContenedor(@RequestBody CreateContenedorRequest request) {
        double pesoToneladas = request.getPesoToneladas();
        double volumenLts = request.getVolumenLts();
        return createContenedor.createNewContenedor(pesoToneladas, volumenLts);
    }

    @PutMapping
    public Contenedor updateContenedor(@RequestBody UpdateContenedorRequest request) {
        double pesoToneladas = request.getPesoToneladas();
        double volumenLts = request.getVolumenLts();
        return updateContenedor.updateContenedor(request.getId(), pesoToneladas, volumenLts);
    }

    @DeleteMapping("/{id}")
    public void deleteContenedor(@PathVariable Integer id){
        deleteContenedor.deleteContenedor(id);
    }
}
