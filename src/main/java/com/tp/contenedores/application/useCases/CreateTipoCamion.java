package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITipoCamionRepository;

import com.tp.contenedores.domain.models.TipoCamion;
import org.springframework.stereotype.Service;

@Service
public class CreateTipoCamion {
    private final ITipoCamionRepository tipoCamionRepository;

    public CreateTipoCamion(ITipoCamionRepository tcr){
        this.tipoCamionRepository = tcr;
    }

    public TipoCamion execute(
            String descripcion,
            Double capacidadMaxPesoToneladas,
            Double capacidadMaxVolumenLts,
            Double consumoCombustiblePromedioLts
    ) {

        TipoCamion tipoCamion = new TipoCamion(null, descripcion, capacidadMaxPesoToneladas,
                                                capacidadMaxVolumenLts, consumoCombustiblePromedioLts);

        return this.tipoCamionRepository.createNew(tipoCamion);
    }
}
