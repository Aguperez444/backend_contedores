package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Cliente;
import org.springframework.stereotype.Service;

@Service
public class CreateCliente {
    private final IClienteRepository clienteRepository;

    public CreateCliente(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente execute(String nombre, String apellido, String email, String telefono, Ciudad ciudad, String calle, String altura, String userId) {

        Cliente cliente = new Cliente(null ,nombre, apellido, email, telefono, ciudad, calle, altura);
        return this.clienteRepository.createNew(cliente);
    }
}
