package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Provincia;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CreateCiudad {

    private final ICiudadRepository ciudadRepository;

    @Transactional
    public Ciudad execute(String nombre, String codigoPostal, Integer provinciaId) {

        Provincia provincia = Provincia.fromId(provinciaId);
        Ciudad ciudad = new Ciudad(null, nombre, codigoPostal, provincia);
        return this.ciudadRepository.createNew(ciudad);
    }
}
