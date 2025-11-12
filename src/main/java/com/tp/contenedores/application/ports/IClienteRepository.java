package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Cliente;

import java.util.List;
import java.util.Optional;

public interface IClienteRepository {
    Optional<Cliente> findById(Integer id);
    List<Cliente> findByNombre(String nombre);
    Cliente createNew(Cliente cliente);
    List<Cliente> findAll();
}
