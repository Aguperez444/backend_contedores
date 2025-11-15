package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITarifaBaseRepository;

import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.domain.exceptions.TipoCamionNotFoundException;
import com.tp.contenedores.domain.models.TarifaBase;
import com.tp.contenedores.domain.models.TipoCamion;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CreateTarifaBase {
    private final ITarifaBaseRepository tarifaBaseRepository;
    private final ITipoCamionRepository tipoCamionRepository;


    @Transactional
    public TarifaBase execute(double costoKm, double costoLitros, int tipoCamionId, double costoGestionTramo) {

        Optional<TipoCamion> tipoCamionOpt = this.tipoCamionRepository.findById(tipoCamionId);
        TipoCamion tipoCamion = tipoCamionOpt.orElseThrow(() -> new TipoCamionNotFoundException(tipoCamionId));

        TarifaBase tarifaBase = new TarifaBase(
                null,
                costoKm,
                costoLitros,
                tipoCamion,
                costoGestionTramo
                );

        return this.tarifaBaseRepository.createNew(tarifaBase);
    }
}
