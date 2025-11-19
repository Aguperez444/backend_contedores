package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Cliente;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CreateCliente {
    private final IClienteRepository clienteRepository;
    private final ICiudadRepository ciudadRepository;


    @Transactional
    public Cliente execute(
            String nombre,
            String apellido,
            String email,
            String telefono,
            Integer ciudadId,
            String calle,
            String altura,
            String userId
    ) throws IllegalArgumentException {

        Optional<Ciudad> ciudadOpt = this.ciudadRepository.findById(ciudadId);
        Ciudad ciudad = ciudadOpt.orElseThrow(() -> new IllegalArgumentException("Ciudad no encontrada con id: " + ciudadId));

        Cliente cliente = new Cliente(null, nombre, apellido, email, telefono, ciudad, calle, altura, userId);

        return this.clienteRepository.createNew(cliente);
    }
}
