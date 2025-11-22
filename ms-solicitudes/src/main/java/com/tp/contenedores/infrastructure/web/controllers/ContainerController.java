package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.*;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateContenedorRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.UpdateContenedorRequest;
import com.tp.contenedores.infrastructure.web.DTO.response.ContenedorEstadoUbicacionResponse;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes/container")
@AllArgsConstructor
public class ContainerController {

    private final ConsultarEstadoContenedor consultarEstadoContenedor ;
    private final CreateContenedor createContenedor;
    private final UpdateContenedor updateContenedor;
    private final DeleteContenedor deleteContenedor;
    private final ConsultarContenedoresPendientesDeEntrega consultarContenedoresPendientesDeEntrega;

    @GetMapping("/state/{contenedorId}")
    public String getEstado(@PathVariable Integer contenedorId) {
        return consultarEstadoContenedor.getEstado(contenedorId);
    }

    @PostMapping
    public Contenedor createNewContenedor(@RequestBody CreateContenedorRequest request) {
        double pesoToneladas = request.getPesoToneladas();
        double volumenLts = request.getVolumenLts();
        return createContenedor.execute(pesoToneladas, volumenLts);
    }

    @PutMapping
    public Contenedor updateContenedor(@RequestBody UpdateContenedorRequest request) {
        double pesoToneladas = request.getPesoToneladas();
        double volumenLts = request.getVolumenLts();
        return updateContenedor.updateContenedor(request.getId(), pesoToneladas, volumenLts);
    }

    @GetMapping("/pendientes")
    public List<ContenedorEstadoUbicacionResponse> getContenedoresPendientesEntrega(){
        return this.consultarContenedoresPendientesDeEntrega.execute();
    }

    @DeleteMapping("/{id}")
    public void deleteContenedor(@PathVariable Integer id){
        deleteContenedor.deleteContenedor(id);
    }
}
