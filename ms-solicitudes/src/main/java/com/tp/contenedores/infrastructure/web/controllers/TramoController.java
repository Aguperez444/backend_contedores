package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.RegistrarFinTramo;
import com.tp.contenedores.application.useCases.RegistrarInicioTramo;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.request.EstadoTramoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solicitudes/tramos")
public class TramoController {


    private final RegistrarInicioTramo registrarInicioTramo;
    private final RegistrarFinTramo registrarFinTramo;

    public TramoController(RegistrarInicioTramo registrarInicioTramo, RegistrarFinTramo registrarFinTramo) {
        this.registrarInicioTramo = registrarInicioTramo;
        this.registrarFinTramo = registrarFinTramo;
    }

    @PutMapping("/inicio")
    public ResponseEntity<Tramo> iniciarTramo(@RequestBody EstadoTramoRequest req){
        Tramo tramoActualizado = registrarInicioTramo.execute(req.getSolicitudId(), req.getTramoId());
        return ResponseEntity.ok(tramoActualizado);
    }

    @PutMapping("/fin")
    public ResponseEntity<Tramo> finalizarTramo(@RequestBody EstadoTramoRequest req){
        Tramo tramoActualizado = registrarFinTramo.execute(req.getSolicitudId(), req.getTramoId());
        return ResponseEntity.ok(tramoActualizado);
    }
}
