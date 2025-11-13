package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITarifaBaseRepository;
import com.tp.contenedores.domain.exceptions.NothingToUpdateException;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.TarifaBaseNotFoundException;
import com.tp.contenedores.domain.models.TarifaBase;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UpdateTarifaBase {
    private final ITarifaBaseRepository tarifaBaseRepository;

    public UpdateTarifaBase(ITarifaBaseRepository tbr){
        this.tarifaBaseRepository = tbr;
    }

    public TarifaBase execute(Integer tarifaId, Double costoKm, Double costoLitros, Double costoGestionTramo ){

        if (tarifaId == null){
            throw new NullIdException("tarifaId es null");
        }

        Optional<TarifaBase> tarifaOpt = this.tarifaBaseRepository.findById(tarifaId);
        TarifaBase tarifaBase = tarifaOpt.orElseThrow(() -> new TarifaBaseNotFoundException(tarifaId));

        if (costoKm == null && costoLitros == null && costoGestionTramo == null){
            throw new NothingToUpdateException();
        }

        Optional.ofNullable(costoKm).ifPresent(tarifaBase::setCostoKm);
        Optional.ofNullable(costoLitros).ifPresent(tarifaBase::setCostoLitros);
        Optional.ofNullable(costoGestionTramo).ifPresent(tarifaBase::setCostoGestionTramo);

        return this.tarifaBaseRepository.update(tarifaBase);
    }

}
