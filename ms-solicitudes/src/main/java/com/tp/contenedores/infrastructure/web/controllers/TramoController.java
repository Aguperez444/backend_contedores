package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.AsignarCamionATramo;
import com.tp.contenedores.application.useCases.RegistrarFinTramo;
import com.tp.contenedores.application.useCases.RegistrarInicioTramo;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.request.AsignarCamionRequest;
import com.tp.contenedores.infrastructure.web.DTO.request.EstadoTramoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solicitudes/tramos")
public class TramoController {

    private final RegistrarInicioTramo registrarInicioTramo;
    private final RegistrarFinTramo registrarFinTramo;
    private final AsignarCamionATramo asignarCamionATramo;

    public TramoController(RegistrarInicioTramo registrarInicioTramo,
                          RegistrarFinTramo registrarFinTramo,
                          AsignarCamionATramo asignarCamionATramo) {
        this.registrarInicioTramo = registrarInicioTramo;
        this.registrarFinTramo = registrarFinTramo;
        this.asignarCamionATramo = asignarCamionATramo;
    }

    @PutMapping("/inicio/{idSolicitud}/{idTramo}")
    public ResponseEntity<Tramo> iniciarTramo(@PathVariable Integer idTramo, @PathVariable Integer idSolicitud){
        Tramo tramoActualizado = registrarInicioTramo.execute(idTramo, idSolicitud);
        return ResponseEntity.ok(tramoActualizado);
    }

    @PutMapping("/fin")
    public ResponseEntity<Tramo> finalizarTramo(@RequestBody EstadoTramoRequest req){
        Tramo tramoActualizado = registrarFinTramo.execute(req.getSolicitudId(), req.getTramoId(),
                req.getLtsCombustibleConsumido(), req.getDistanciaRecorridaKm());

        return ResponseEntity.ok(tramoActualizado);
    }

    @PutMapping("/asignar-camion")
    public ResponseEntity<Tramo> asignarCamion(@RequestBody AsignarCamionRequest req){
        Tramo tramoActualizado = asignarCamionATramo.execute(req.getSolicitudId(),req.getTramoId(), req.getCamionId());
        return ResponseEntity.ok(tramoActualizado);
    }
}
