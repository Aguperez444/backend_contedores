package com.tp.contenedores.application.ports;



import com.tp.contenedores.domain.models.TarifaBase;

import java.util.List;
import java.util.Optional;

public interface ITarifaBaseRepository {
    Optional<TarifaBase> findById(Integer id);
    TarifaBase createNew(TarifaBase tarifaBase);
    TarifaBase update(TarifaBase tarifaBase);
    void delete(TarifaBase tarifaBase);
    List<TarifaBase> findAll();
    TarifaBase findByParameters(Double volumenContenedorLts, Double pesoContenedorToneladas);
}
