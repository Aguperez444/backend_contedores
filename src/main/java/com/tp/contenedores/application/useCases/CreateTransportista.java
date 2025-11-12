package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.models.Transportista;
import org.springframework.stereotype.Service;

@Service
public class CreateTransportista {
    private final ITransportistaRepository transportistaRepository;

    public CreateTransportista(ITransportistaRepository tr){
        this.transportistaRepository = tr;
    }

    public Transportista execute(
                                 String nombre,
                                 String apellido,
                                 String email,
                                 String telefono
                                 ) {

        Transportista transportista = new Transportista(null, nombre, apellido, email, telefono);

        return this.transportistaRepository.createNew(transportista);
    }
}
