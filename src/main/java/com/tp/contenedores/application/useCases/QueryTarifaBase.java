package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITarifaBaseRepository;
import com.tp.contenedores.domain.exceptions.TarifaBaseNotFoundException;
import com.tp.contenedores.domain.models.TarifaBase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QueryTarifaBase {

    private final ITarifaBaseRepository tarifaBaseRepository;

    public QueryTarifaBase(ITarifaBaseRepository cr){
        this.tarifaBaseRepository = cr;
    }

    @Transactional(readOnly = true)
    public List<TarifaBase> getAll() {
        return tarifaBaseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public TarifaBase findById(Integer id) {
        return tarifaBaseRepository.findById(id).orElseThrow(() -> new TarifaBaseNotFoundException(id));
    }
}
