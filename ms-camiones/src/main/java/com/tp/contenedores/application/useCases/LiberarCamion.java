package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICamionRepository;
import com.tp.contenedores.domain.exceptions.CamionNotFoundException;
import com.tp.contenedores.domain.models.Camion;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LiberarCamion {

    private final ICamionRepository camionRepository;


    public Boolean execute(Integer camionId){
        Camion camion = camionRepository.findById(camionId).orElseThrow(() -> new CamionNotFoundException(camionId));

        camion.setDisponible(true);

        return camionRepository.update(camion).getDisponible() == true;
    }
}
