package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICamionRepository;
import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.application.ports.ITransportistaRepository;
import com.tp.contenedores.domain.exceptions.*;
import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.domain.models.TipoCamion;
import com.tp.contenedores.domain.models.Transportista;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UpdateCamion {
    private final ICamionRepository camionRepository;
    private final ITipoCamionRepository tipoCamionRepository;
    private final ITransportistaRepository transportistaRepository;

    public Camion execute(
             Integer camionId,
             Integer tipoCamionId,
             Double capacidad_max_peso_ton,
             Double capacidad_max_vol_lts,
             Double consumo_combustible_por_km_lts,
             Double costo_base_km,
             Boolean disponible,
             Integer transportistaId
    ){

        if (camionId == null){
            throw new NullIdException("tarifaId es null");
        }

        Optional<Camion> camionOpt = this.camionRepository.findById(camionId);
        Camion camion = camionOpt.orElseThrow(() -> new CamionNotFoundException(camionId));

        if (tipoCamionId == null && capacidad_max_peso_ton == null && capacidad_max_vol_lts == null
        && consumo_combustible_por_km_lts == null && costo_base_km == null && disponible == null && transportistaId == null){
            throw new NothingToUpdateException();
        }

        //TODO no sé si debería venir el nuevo tipoCamion desde el front o capaz el front manda nuevo peso y volumen
        //TODO y el back se encarga de asignar el tipoCamion correcto - revisar
        TipoCamion tipoCamion = this.tipoCamionRepository.findById(tipoCamionId).orElseThrow(() -> new TipoCamionNotFoundException(tipoCamionId));



        Transportista transportista = this.transportistaRepository.findById(transportistaId).orElseThrow(() -> new TransportistaNotFoundException(transportistaId));

        Optional.ofNullable(tipoCamion).ifPresent(camion::setTipoCamion);
        Optional.ofNullable(capacidad_max_peso_ton).ifPresent(camion::setCapacidadMaxPesoToneladas);
        Optional.ofNullable(capacidad_max_vol_lts).ifPresent(camion::setCapacidadMaxVolumenLts);
        Optional.ofNullable(consumo_combustible_por_km_lts).ifPresent(camion::setConsumoCombustiblePorKmLts);
        Optional.ofNullable(costo_base_km).ifPresent(camion::setCostoBasePorKm);
        Optional.ofNullable(disponible).ifPresent(camion::setDisponible);
        Optional.ofNullable(transportista).ifPresent(camion::setTransportista);

        return this.camionRepository.update(camion); //TODO CHEQUEAR EL UPDATE COMO FUNCIONA RESPECTO AL TRANSPORTISTA Y AL TIPOCAMIÓN
    }

}
