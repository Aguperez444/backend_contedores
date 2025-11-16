package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.domain.models.Cliente;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class QueryCliente {

    private final IClienteRepository clienteRepository;

    public List<Cliente> getAll(){return this.clienteRepository.findAll();}

    public Cliente findById(Integer id){
        if (id == null){
            throw new NullIdException("id es null");
        }
        return this.clienteRepository.findById(id).orElse(null);
    }

}
