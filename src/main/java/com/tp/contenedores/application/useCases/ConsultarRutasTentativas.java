package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IDepositoRepository;
import com.tp.contenedores.application.ports.IOSRMAdapter;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.service.CrearCoordenadasOSRM;
import com.tp.contenedores.domain.service.SeleccionDepositos;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public List<Ruta> consultarRutasTentativas(double origenLon, double origenLat, String calleOrigen, Integer alturaOrigen, Ciudad ciudadOrigen,
                                                            double destinoLon, double destinoLat, String calleDestino, Integer alturaDestino, Ciudad ciudadDestino){

        List<Deposito> depositos = depositoRepository.findAll();

        GeoLocalizacion origen = new GeoLocalizacion(null, origenLat, origenLon);
        GeoLocalizacion destino = new GeoLocalizacion(null, destinoLat, destinoLon);

        List<Deposito> depositosConvenientes = SeleccionDepositos.seleccionarDepositos(
                origen,
                destino,
                depositos
        );

        List<Ruta> rutas = new ArrayList<>();

        if (depositosConvenientes.isEmpty()) {

            String coordenadas = crearCoordenadasOSRM.crearCoordenadas(origen, destino);
            OSRMRouteResponse rutaOSRM = osrmAdapter.consultarRuta(coordenadas);

            Ruta ruta = new Ruta(null , 1, 0,
                    origen, calleOrigen, alturaOrigen, ciudadOrigen,
                    destino, calleDestino, alturaDestino, ciudadDestino);

            rutas.add(ruta);
        } else {
            String coordenadas = crearCoordenadasOSRM.crearCoordenadas(origen, depositosConvenientes.getFirst().getLocalizacion());
            OSRMRouteResponse rutaOSRM = osrmAdapter.consultarRuta(coordenadas);
            rutas.add(rutaOSRM);

            for(int i = 0; i < depositosConvenientes.size()-1; i++){
                coordenadas = crearCoordenadasOSRM.crearCoordenadas(
                        depositosConvenientes.get(i).getLocalizacion(),
                        depositosConvenientes.get(i+1).getLocalizacion());
                rutaOSRM = osrmAdapter.consultarRuta(coordenadas);
                rutas.add(rutaOSRM);
            }

            coordenadas = crearCoordenadasOSRM.crearCoordenadas(
                    depositosConvenientes.getLast().getLocalizacion(),
                    destino);
            rutaOSRM = osrmAdapter.consultarRuta(coordenadas);
            rutas.add(rutaOSRM);
        }

        return rutas;

    }
}
