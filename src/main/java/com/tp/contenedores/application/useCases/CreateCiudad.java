package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Provincia;
import org.springframework.stereotype.Service;

@Service
public class CreateCiudad {
    private final ICiudadRepository ciudadRepository;

    public CreateCiudad(ICiudadRepository ciudadRepository){
        this.ciudadRepository = ciudadRepository;
    }

    public Ciudad execute(String nombre, String codigoPostal, Integer provinciaId) {

        Provincia provincia = Provincia.fromId(provinciaId);
        Ciudad ciudad = new Ciudad(null, nombre, codigoPostal, provincia);
        return this.ciudadRepository.createNew(ciudad);
    }
}
