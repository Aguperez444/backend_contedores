package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.RegistrarSolicitudTraslado;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateSolicitudRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/solicitudes/solicitud")
public class SolicitudController {

    private final RegistrarSolicitudTraslado registrarSolicitudTraslado;

    public SolicitudController(RegistrarSolicitudTraslado registrarSolicitudTraslado) {
        this.registrarSolicitudTraslado = registrarSolicitudTraslado;
    }

    @PostMapping
    public Solicitud createNewSolicitud(@RequestBody CreateSolicitudRequest request){

        return registrarSolicitudTraslado.execute(
                request.getClienteId(),
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                request.getTelefono(),
                request.getCiudadId(),
                request.getCalle(),
                request.getAltura(),
                request.getUserId(),
                request.getPesoToneladas(),
                request.getVolumenLts(),
                request.getLatitudOrigen(),
                request.getLongitudOrigen(),
                request.getLatitudDestino(),
                request.getLongitudDestino()
        );

    }
}
