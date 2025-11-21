package com.tp.contenedores.infrastructure.web.controllers;



import com.tp.contenedores.application.useCases.CreateTransportista;

import com.tp.contenedores.application.useCases.QueryTransportista;
import com.tp.contenedores.domain.models.Transportista;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateTransportistaRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/camiones/transportista")
public class TransportistaController {
    private final CreateTransportista createTransportista;
    private final QueryTransportista queryTransportista;

    @PostMapping() // POST http://localhost:3000/api/transportista
    public Transportista createNew(@RequestBody CreateTransportistaRequest request) {

        return this.createTransportista.execute(
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                request.getTelefono(),
                request.getUserId()
        );

    }

    @GetMapping() // GET http://localhost:3000/api/transportista
    public List<Transportista> getAll(){
        return this.queryTransportista.getAll();
    }
}
