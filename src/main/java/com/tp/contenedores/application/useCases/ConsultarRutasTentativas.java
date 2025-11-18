package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IDepositoRepository;
import com.tp.contenedores.application.ports.IOSRMAdapter;
import com.tp.contenedores.domain.models.*;
import com.tp.contenedores.domain.service.CrearCoordenadasOSRM;
import com.tp.contenedores.domain.service.SeleccionDepositos;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.ResultadoTramoResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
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

    public Ruta consultarRutaTentativa(double origenLon, double origenLat, String calleOrigen, String alturaOrigen, Ciudad ciudadOrigen,
                                       double destinoLon, double destinoLat, String calleDestino, String alturaDestino, Ciudad ciudadDestino){

        List<Deposito> depositos = depositoRepository.findAll();

        GeoLocalizacion origen = new GeoLocalizacion(null, origenLat, origenLon);
        GeoLocalizacion destino = new GeoLocalizacion(null, destinoLat, destinoLon);

        List<Deposito> depositosConvenientes = SeleccionDepositos.seleccionarDepositos(
                origen,
                destino,
                depositos
        );

        List<Tramo> tramos = new ArrayList<>();
        double distanciaTotal = 0;
        double tiempoTotal = 0;

        if (depositosConvenientes.isEmpty()) {
            int orden = 1;
            TipoTramo tipoTramo = TipoTramo.OrigenDestino;
            ResultadoTramoResponse resultadoTramo = calcularTramo(origen, destino, orden, tipoTramo);
            Tramo tramo = resultadoTramo.getTramo();
            distanciaTotal += resultadoTramo.getDistancia();
            tiempoTotal += resultadoTramo.getDuracion();

            tramos.add(tramo);

        } else {

            int orden = 1;
            TipoTramo tipoTramo = TipoTramo.OrigenDestino;
            ResultadoTramoResponse resultadoTramo = calcularTramo(origen, depositosConvenientes.getFirst().getLocalizacion(), orden, tipoTramo);
            Tramo tramo = resultadoTramo.getTramo();
            distanciaTotal += resultadoTramo.getDistancia();
            tiempoTotal += resultadoTramo.getDuracion();

            tramos.add(tramo);

            for(int i = 0; i < depositosConvenientes.size()-1; i++){
                orden++;
                tipoTramo = TipoTramo.DepositoDestino;
                resultadoTramo = calcularTramo(depositosConvenientes.get(i).getLocalizacion(),
                        depositosConvenientes.get(i+1).getLocalizacion(),
                        orden, tipoTramo);
                tramo = resultadoTramo.getTramo();
                distanciaTotal += resultadoTramo.getDistancia();
                tiempoTotal += resultadoTramo.getDuracion();
                tramos.add(tramo);
            }

            orden++;
            tipoTramo = TipoTramo.DepositoDestino;
            resultadoTramo = calcularTramo(depositosConvenientes.getLast().getLocalizacion(),
                    destino,
                    orden, tipoTramo);
            tramo = resultadoTramo.getTramo();
            distanciaTotal += resultadoTramo.getDistancia();
            tiempoTotal += resultadoTramo.getDuracion();
            tramos.add(tramo);
        }
        return new  Ruta(null ,
                origen, calleOrigen, alturaOrigen, ciudadOrigen,
                destino, calleDestino, alturaDestino, ciudadDestino,
                tramos, distanciaTotal, tiempoTotal, 0.0, 0.0, 0.0
                );

    }


    private ResultadoTramoResponse calcularTramo(GeoLocalizacion pto1, GeoLocalizacion pto2, int orden, TipoTramo tipoTramo){
        String coordenadas = crearCoordenadasOSRM.crearCoordenadas(pto1, pto2);
        OSRMRouteResponse tramoOSRM = osrmAdapter.consultarRuta(coordenadas);

        System.out.println(tramoOSRM.getRoutes());
        
        EstadoTramo estadoTramo = EstadoTramo.Pendiente;
        double duracion = tramoOSRM.getRoutes().getDuration();
        double distancia = tramoOSRM.getRoutes().getDistance();
        Date fechaActual = new Date();
        Date fechaFin = new Date(fechaActual.getTime() + (long) duracion * 1000);
        Tramo tramo = new Tramo(
                null, orden, tipoTramo, estadoTramo, pto1, pto2, null, null,
                null, fechaActual, fechaFin, null, null, null
        );

        return new ResultadoTramoResponse(tramo, distancia, duracion);
    }
}
