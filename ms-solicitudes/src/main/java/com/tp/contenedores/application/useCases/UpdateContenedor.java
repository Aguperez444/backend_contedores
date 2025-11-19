package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.domain.exceptions.ContenedorNotFoundException;
import com.tp.contenedores.domain.models.Contenedor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UpdateContenedor {
    private final IContenedorRepository contenedorORMRepository;
    public UpdateContenedor(IContenedorRepository contenedorORMRepository){
        this.contenedorORMRepository = contenedorORMRepository;
    }
    public Contenedor updateContenedor(Integer id, double pesoToneladas, double volumenLts){
        //Busco contenedor
        Optional<Contenedor> contenedor = contenedorORMRepository.findById(id);
        //Tiro error si no existe
        if(contenedor.isEmpty()){
            throw new ContenedorNotFoundException(id);
        }
        //Actualizo los datos
        contenedor.get().setPesoToneladas(pesoToneladas);
        contenedor.get().setVolumenLts(volumenLts);
        //Devuelvo el contenedor actualizado
        return contenedorORMRepository.update(contenedor.get());
    }
}
