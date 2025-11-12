package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.models.Transportista;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QueryTransportista {

    private final ITransportistaRepository transportistaRepository;

    public QueryTransportista(ITransportistaRepository tr){
        this.transportistaRepository = tr;
    }

    @Transactional(readOnly = true)
    public List<Transportista> getAll() {
        return transportistaRepository.findAll();
    }
}