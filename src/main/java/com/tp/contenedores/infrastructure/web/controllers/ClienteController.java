package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.CreateCliente;
import com.tp.contenedores.domain.models.Cliente;
import com.tp.contenedores.infrastructure.web.DTO.request.CreateClienteRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cliente")
public class ClienteController {
    private final CreateCliente createCliente;

    public ClienteController(CreateCliente createCliente) {
        this.createCliente = createCliente;
    }

    @PostMapping() // POST http://localhost:3000/api/cliente
    public Cliente createNew(@RequestBody CreateClienteRequest request) {

        return this.createCliente.execute(request.getNombre(), request.getApellido(), request.getEmail(),
                request.getTelefono(), request.getCiudadId(), request.getCalle(), request.getAltura(),
                request.getUserId());

    }
}




