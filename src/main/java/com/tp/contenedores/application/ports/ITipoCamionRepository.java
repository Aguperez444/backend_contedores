package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.TipoCamion;

import java.util.List;
import java.util.Optional;

public interface ITipoCamionRepository {
    Optional<TipoCamion> findById(Integer id);
    TipoCamion createNew(TipoCamion tipoCamion);
    List<TipoCamion> findAll();
}
