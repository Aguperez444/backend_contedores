package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICamionRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.Camion;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryCamion {
    private final ICamionRepository camionRepository;

    @Transactional(readOnly=true)
    public List<Camion> getAll(){return this.camionRepository.findAll();}

    public Camion findById(Integer id){
        if (id == null){
            throw new NullIdException("id es null");
        }
        return this.camionRepository.findById(id).orElse(null);
    }


}
