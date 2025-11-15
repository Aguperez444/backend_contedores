package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.domain.models.Ciudad;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryCiudades {

    private final ICiudadRepository ciudadRepository;

    @Transactional(readOnly = true)
    public List<Ciudad> getAll() {
        return ciudadRepository.findAll();
    }
}
