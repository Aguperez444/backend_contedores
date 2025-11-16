package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.ConsultarRutasTentativas;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.infrastructure.web.DTO.request.GetRutasTentativasRequest;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/route")
@AllArgsConstructor
public class RouteController {

    private final ConsultarRutasTentativas consultarRutasTentativas;


    @PostMapping("/tentativas")
    public Ruta getTentativas(@RequestBody GetRutasTentativasRequest req){

        return consultarRutasTentativas.consultarRutaTentativa(
                req.getOrigenLng(),
                req.getOrigenLat(),
                req.getCalleOrigen(), req.getAlturaOrigen(), req.getCiudadOrigen(),
                req.getDestinoLng(),
                req.getDestinoLat(),
                req.getCalleDestino(), req.getAlturaDestino(), req.getCiudadDestino()
        );
    }

    @PostMapping
    public Ruta crearRuta(@RequestBody Ruta ruta){
        return null;
    }
}
