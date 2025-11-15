package com.tp.contenedores.domain.service;

import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrearCoordenadasOSRM {

    public String crearCoordenadas(GeoLocalizacion origen, GeoLocalizacion destino, List<Deposito> depositos){
        StringBuilder coordenadasStr = new StringBuilder();

        coordenadasStr.append(origen.getLongitud())
                .append(",")
                .append(origen.getLatitud());

        for(Deposito deposito : depositos){
            coordenadasStr.append(";")
                    .append(deposito.getLocalizacion().getLongitud())
                    .append(",")
                    .append(deposito.getLocalizacion().getLatitud());
        }

        coordenadasStr.append(";")
                .append(destino.getLongitud())
                .append(",")
                .append(destino.getLatitud());

        return coordenadasStr.toString();
    }

}
