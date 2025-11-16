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
    public List<OSRMRouteResponse> getTentativas(@RequestBody GetRutasTentativasRequest req){

        return consultarRutasTentativas.consultarRutasTentativas(
                req.getOrigenLng(),
                req.getOrigenLat(),
                req.getDestinoLng(),
                req.getDestinoLat()
        );
    }

    @PostMapping
    public Ruta crearRuta(@RequestBody Ruta ruta){
        return null;
    }
}
