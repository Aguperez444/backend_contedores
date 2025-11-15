package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.domain.exceptions.ContenedorNotFoundException;
import com.tp.contenedores.domain.models.Contenedor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeleteContenedor {
    private final IContenedorRepository contenedorRepository;
    public DeleteContenedor(IContenedorRepository contendorRepository){
        this.contenedorRepository = contendorRepository;
    }

    public void deleteContenedor(Integer id){
        Optional<Contenedor> contenedor = contenedorRepository.findById(id);
        if (contenedor.isEmpty()) { throw new ContenedorNotFoundException(id);}
        //Elimino el contenedor
        contenedorRepository.deleteById(id);
    }
}
