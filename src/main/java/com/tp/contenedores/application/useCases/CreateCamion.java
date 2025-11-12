package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICamionRepository;
import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.exceptions.TipoCamionNotFoundException;
import com.tp.contenedores.domain.exceptions.TransportistaNotFoundException;
import com.tp.contenedores.domain.models.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CreateCamion {
    private final ICamionRepository camionRepository;
    private final ITipoCamionRepository tipoCamionRepository;
    private final ITransportistaRepository transportistaRepository;

    public CreateCamion(ICamionRepository cr, ITipoCamionRepository tcr, ITransportistaRepository tr){
        this.camionRepository = cr;
        this.tipoCamionRepository = tcr;
        this.transportistaRepository = tr;
    }

    public Camion execute(
            Integer tipoCamionId,
            String patente,
            Double capacidad_max_peso_ton,
            Double capacidad_max_vol_lts,
            Double consumo_combustible_por_km_lts,
            Double costo_base_km,
            Boolean disponible,
            Integer transportistaId
            ) {


        Optional<TipoCamion> tipoCamionOpt = this.tipoCamionRepository.findById(tipoCamionId);
        TipoCamion tipoCamion = tipoCamionOpt.orElseThrow(() -> new TipoCamionNotFoundException(tipoCamionId));

        Optional<Transportista> transportistaOpt = this.transportistaRepository.findById(transportistaId);
        Transportista transportista = transportistaOpt.orElseThrow(() -> new TransportistaNotFoundException(transportistaId));

        Camion new_camion = new Camion(
                null,
                tipoCamion,
                patente,
                capacidad_max_peso_ton,
                capacidad_max_vol_lts,
                consumo_combustible_por_km_lts,
                costo_base_km,
                disponible,
                transportista
                );

        return this.camionRepository.createNew(new_camion);
    }
}