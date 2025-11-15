package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IDepositoRepository;
import com.tp.contenedores.application.ports.IOSRMAdapter;
import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import com.tp.contenedores.domain.service.CrearCoordenadasOSRM;
import com.tp.contenedores.domain.service.SeleccionDepositos;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultarRutasTentativas {

    private final IDepositoRepository depositoRepository;
    private final CrearCoordenadasOSRM crearCoordenadasOSRM;
    private final IOSRMAdapter osrmAdapter;
    public ConsultarRutasTentativas(IDepositoRepository depositoRepository,
                                    CrearCoordenadasOSRM crearCoordenadasOSRM,
                                    IOSRMAdapter osrmAdapter){

        this.depositoRepository = depositoRepository;
        this.crearCoordenadasOSRM = crearCoordenadasOSRM;
        this.osrmAdapter = osrmAdapter;
    }

    public OSRMRouteResponse consultarRutasTentativas(double origenLon, double origenLat, double destinoLon, double destinoLat){

        List<Deposito> depositos = depositoRepository.findAll();

        GeoLocalizacion origen = new GeoLocalizacion(null, origenLat, origenLon);
        GeoLocalizacion destino = new GeoLocalizacion(null, destinoLat, destinoLon);

        List<Deposito> depositosConvenientes = SeleccionDepositos.seleccionarDepositos(
                origen,
                destino,
                depositos
        );
        String coordenadas = crearCoordenadasOSRM.crearCoordenadas(origen, destino, depositosConvenientes);
        return osrmAdapter.consultarRuta(coordenadas);

    }
}
