package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.domain.models.Ciudad;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QueryCiudades {

    private final ICiudadRepository ciudadRepository;

    public QueryCiudades(ICiudadRepository ciudadRepository){
        this.ciudadRepository = ciudadRepository;
    }

    @Transactional(readOnly = false)
    public List<Ciudad> getAll() {
        return ciudadRepository.findAll();
    }
}
