package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITipoCamionRepository;

import com.tp.contenedores.domain.models.TipoCamion;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CreateTipoCamion {
    private final ITipoCamionRepository tipoCamionRepository;


    @Transactional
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
