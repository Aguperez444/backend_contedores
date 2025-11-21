package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.models.Transportista;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CreateTransportista {
    private final ITransportistaRepository transportistaRepository;


    @Transactional
    public Transportista execute(
                                 String nombre,
                                 String apellido,
                                 String email,
                                 String telefono,
                                 String userId
                                 ) {

        Transportista transportista = new Transportista(null, nombre, apellido, email, telefono,userId);

        return this.transportistaRepository.createNew(transportista);
    }
}
