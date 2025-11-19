package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Deposito;

import java.util.List;
import java.util.Optional;

public interface IDepositoRepository {
    Optional<Deposito> findById(Integer id);
    Deposito createNew(Deposito deposito);
    Deposito update(Deposito deposito);
    void delete(Deposito deposito);
    List<Deposito> findAll();
}
