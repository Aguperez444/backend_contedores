package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.domain.models.TipoCamion;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QueryTipoCamion {

    private final ITipoCamionRepository tipoCamionRepository;

    public QueryTipoCamion(ITipoCamionRepository tcr){
        this.tipoCamionRepository = tcr;
    }

    @Transactional(readOnly = true)
    public List<TipoCamion> getAll() {
        return tipoCamionRepository.findAll();
    }
}
