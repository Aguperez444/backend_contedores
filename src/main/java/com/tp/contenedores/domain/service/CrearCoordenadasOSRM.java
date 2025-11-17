package com.tp.contenedores.domain.service;

import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrearCoordenadasOSRM {

    public String crearCoordenadas(GeoLocalizacion origen, GeoLocalizacion destino){

        return origen.getLongitud() +
                "," +
                origen.getLatitud() +
                ";" +
                destino.getLongitud() +
                "," +
                destino.getLatitud();
    }

}
