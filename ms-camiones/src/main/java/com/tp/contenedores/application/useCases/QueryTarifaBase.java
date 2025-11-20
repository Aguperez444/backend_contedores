package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITarifaBaseRepository;
import com.tp.contenedores.domain.exceptions.TarifaBaseNotFoundException;
import com.tp.contenedores.domain.models.TarifaBase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryTarifaBase {

    private final ITarifaBaseRepository tarifaBaseRepository;


    @Transactional(readOnly = true)
    public List<TarifaBase> getAll() {
        return tarifaBaseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public TarifaBase findById(Integer id) {
        return tarifaBaseRepository.findById(id).orElseThrow(() -> new TarifaBaseNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public TarifaBase findByParameters(Double volumenContenedorLts, Double pesoContenedorToneladas){
        return this.tarifaBaseRepository.findByParameters(volumenContenedorLts, pesoContenedorToneladas);
    }

}
