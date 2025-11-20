package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.domain.exceptions.ClienteNotFoundException;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.Cliente;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor

public class QueryCliente {

    private final IClienteRepository clienteRepository;

    @Transactional(readOnly = true)
    public List<Cliente> getAll(){return this.clienteRepository.findAll();}

    @Transactional(readOnly = true)
    public Cliente findById(Integer id){
        if (id == null){
            throw new NullIdException("id es null");
        }
        return this.clienteRepository.findById(id).orElseThrow(() -> new ClienteNotFoundException(id));
    }

}
