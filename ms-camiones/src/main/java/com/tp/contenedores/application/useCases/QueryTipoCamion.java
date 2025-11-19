package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.domain.models.TipoCamion;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryTipoCamion {

    private final ITipoCamionRepository tipoCamionRepository;

    @Transactional(readOnly = true)
    public List<TipoCamion> getAll() {
        return tipoCamionRepository.findAll();
    }
}
