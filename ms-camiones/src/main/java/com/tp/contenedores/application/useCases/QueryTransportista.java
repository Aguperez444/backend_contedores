package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.models.Transportista;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryTransportista {

    private final ITransportistaRepository transportistaRepository;

    @Transactional(readOnly = true)
    public List<Transportista> getAll() {
        return transportistaRepository.findAll();
    }
}