package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.ConsultarRutasTentativas;
import com.tp.contenedores.application.useCases.RegistrarFinTramo;
import com.tp.contenedores.application.useCases.RegistrarInicioTramo;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.request.EstadoTramoRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.GetRutasTentativasRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes/route")
@AllArgsConstructor
public class RouteController {

    private final ConsultarRutasTentativas consultarRutasTentativas;


    @PostMapping("/tentativas")
    public ResponseEntity<List<Ruta>> getTentativas(@RequestBody GetRutasTentativasRequest req){

        List<Ruta> rutas = consultarRutasTentativas.execute(
                req.getOrigenLng(),
                req.getOrigenLat(),
                req.getCalleOrigen(), req.getAlturaOrigen(), req.getCiudadOrigenId(),
                req.getDestinoLng(),
                req.getDestinoLat(),
                req.getCalleDestino(), req.getAlturaDestino(), req.getCiudadDestinoId(),
                req.getContenedorId()
        );
        return ResponseEntity.ok(rutas);
    }

}
