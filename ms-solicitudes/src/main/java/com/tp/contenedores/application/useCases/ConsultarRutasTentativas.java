package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.*;
import com.tp.contenedores.domain.exceptions.CiudadNotFoundException;
import com.tp.contenedores.domain.exceptions.ContenedorNotFoundException;
import com.tp.contenedores.domain.models.*;
import com.tp.contenedores.domain.service.CrearCoordenadasOSRM;
import com.tp.contenedores.domain.service.SeleccionDepositos;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRoute;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.ResultadoTramoResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class ConsultarRutasTentativas {

    private final ICiudadRepository ciudadRepository;
    private final IDepositoRepository depositoRepository;
    private final IContenedorRepository contenedorRepository;
    private final CrearCoordenadasOSRM crearCoordenadasOSRM;
    private final IOSRMAdapter osrmAdapter;
    private final IMSCamionesAdapter msCamionesAdapter;


    public List<Ruta> execute(Double origenLon, Double origenLat, String calleOrigen, String alturaOrigen,
                              Integer ciudadOrigenId, Double destinoLon, Double destinoLat, String calleDestino,
                              String alturaDestino, Integer ciudadDestinoId, Integer contenedorId){

        // buscar el contenedor de la solicitud para el cual se van a calcular los tramos
        Contenedor contenedor = contenedorRepository.findById(contenedorId).orElseThrow(() -> new ContenedorNotFoundException(contenedorId));

        // buscar las ciudades de origen y destino recibidas, y lanzar exception si corresponde
        Ciudad ciudadOrigen = ciudadRepository.findById(ciudadOrigenId).orElseThrow(() -> new CiudadNotFoundException(ciudadOrigenId));
        Ciudad ciudadDestino = ciudadRepository.findById(ciudadDestinoId).orElseThrow(() -> new CiudadNotFoundException(ciudadDestinoId));

        // buscar la lista de depósitos
        List<Deposito> depositos = depositoRepository.findAll();

        // crear las entidades de geolocalización basándonos en las coordenadas recibidas
        GeoLocalizacion origen = new GeoLocalizacion(null, origenLat, origenLon);
        GeoLocalizacion destino = new GeoLocalizacion(null, destinoLat, destinoLon);

        // obtener el listado de los depositos que nos conviene utilizar
        List<Deposito> depositosConvenientes = SeleccionDepositos.seleccionarDepositos(origen, destino, depositos);


        List<List<Tramo>> tramosPorRuta = new ArrayList<>();

        // añadir listas para las rutas alternativas
        tramosPorRuta.add(new ArrayList<>());
        tramosPorRuta.add(new ArrayList<>());

        double[] distanciaPorRuta = new double[2];
        double[] tiempoPorRuta = new double[2];



        if (depositosConvenientes.isEmpty()) {
            // No es conveniente pasar por ningún depósito entre origen y destino
            int orden = 1;
            TipoTramo tipoTramo = TipoTramo.OrigenDestino; // Asignar el tipo de tramo correspondiente
            List<ResultadoTramoResponse> resultadoTramoList = calcularTramos(origen, destino, orden, tipoTramo,
                    contenedor, null, null);

            procesarTramos(tramosPorRuta, distanciaPorRuta, tiempoPorRuta, resultadoTramoList);

        } else {
            // contador de tramos para definir el orden de cada uno
            int ordenTramo = 1;

            // se asigna el tipo tramo correspondiente
            TipoTramo tipoTramo = TipoTramo.OrigenDeposito;
            List<ResultadoTramoResponse> resultadoTramos = calcularTramos(origen,
                    depositosConvenientes.getFirst().getLocalizacion(), ordenTramo, tipoTramo, contenedor,
                    null, depositosConvenientes.getFirst());

            procesarTramos(tramosPorRuta, distanciaPorRuta, tiempoPorRuta, resultadoTramos);
            // bucle para los tramos intermedios

            for (int i = 0; i <= depositosConvenientes.size() - 2; i++) {
                ordenTramo++;
                tipoTramo = TipoTramo.DepositoDeposito;

                //obtener lista con las fechas fin de los tramos anteriores
                List<Date> fechasFinAnteriores = new ArrayList<>();
                for (List<Tramo> listaTramosRuta : tramosPorRuta) {
                    fechasFinAnteriores.add(listaTramosRuta.get(i).getFechaHoraFinEstimada());
                }

                // calcular tramos posibles entre depósito actual y siguiente
                resultadoTramos = calcularTramos(
                        depositosConvenientes.get(i).getLocalizacion(),
                        depositosConvenientes.get(i + 1).getLocalizacion(),
                        ordenTramo, tipoTramo, contenedor,
                        depositosConvenientes.get(i), depositosConvenientes.get(i+1),
                        fechasFinAnteriores);

                procesarTramos(tramosPorRuta, distanciaPorRuta, tiempoPorRuta, resultadoTramos);
            }
            // para el último tramo
            ordenTramo++;
            // se asigna el tipo tramo correspondiente
            tipoTramo = TipoTramo.DepositoDestino;
            // se obtiene la fecha fin del último tramo de la lista de cada ruta tentativa
            List<Date> fechasFinAnteriores = new ArrayList<>();
            for (List<Tramo> listaTramosRuta : tramosPorRuta) {
                fechasFinAnteriores.add(listaTramosRuta.getLast().getFechaHoraFinEstimada());
            }

            // se calcula el tramo final
            resultadoTramos = calcularTramos(depositosConvenientes.getLast().getLocalizacion(),
                    destino, ordenTramo, tipoTramo, contenedor, depositosConvenientes.getLast(), null, fechasFinAnteriores);

            procesarTramos(tramosPorRuta, distanciaPorRuta, tiempoPorRuta, resultadoTramos);
        }

        List<Ruta> rutasTentativas = new ArrayList<>();

        for (int i = 0; i < tramosPorRuta.size(); i++) {

            Double costoEstimado = calculateCostoEstimadoRuta(tramosPorRuta.get(i), contenedor);

            Ruta newRuta = new Ruta(null, tramosPorRuta.get(i).size(), depositosConvenientes.size(),
                    origen, calleOrigen, alturaOrigen, ciudadOrigen,
                    destino, calleDestino, alturaDestino, ciudadDestino,
                    tramosPorRuta.get(i), distanciaPorRuta[i], tiempoPorRuta[i], null, costoEstimado, null
            );
            rutasTentativas.add(newRuta);
        }
        return rutasTentativas;
    }

    private void procesarTramos(List<List<Tramo>> tramosPorRuta, double[] distanciaPorRuta, double[] tiempoPorRuta, List<ResultadoTramoResponse> resultadoTramoList) {
        for (int i = 0; i < resultadoTramoList.size(); i++) {
            ResultadoTramoResponse resultadoTramo = resultadoTramoList.get(i);
            Tramo tramo = resultadoTramo.getTramo();
            // acumulamos distancia y tiempo totales
            distanciaPorRuta[i] += resultadoTramo.getDistancia();
            tiempoPorRuta[i] += resultadoTramo.getDuracion();
            // añadimos tramo a la ruta que corresponda
            tramosPorRuta.get(i).add(tramo);
        }
    }

    private List<ResultadoTramoResponse> calcularTramos(GeoLocalizacion pto1, GeoLocalizacion pto2, int orden,
                                                        TipoTramo tipoTramo, Contenedor contenedor,
                                                        Deposito depositoOrigen, Deposito depositoDestino){
        return calcularTramos(pto1, pto2, orden, tipoTramo, contenedor, depositoOrigen, depositoDestino, null);
    }

    private List<ResultadoTramoResponse> calcularTramos(GeoLocalizacion pto1, GeoLocalizacion pto2, int orden,
                                                        TipoTramo tipoTramo, Contenedor contenedor, Deposito depositoOrigen,
                                                        Deposito depositoDestino, List<Date> fechasAnteriores){

        String coordenadas = crearCoordenadasOSRM.crearCoordenadas(pto1, pto2);
        OSRMRouteResponse tramoOSRM = osrmAdapter.consultarRuta(coordenadas);

        System.out.println(tramoOSRM.getRoutes()); // TODO: DEBUG
        
        EstadoTramo estadoTramo = EstadoTramo.Pendiente; // crea la variable de estado del tramo en pendiente

        List<OSRMRoute> routes = tramoOSRM.getRoutes(); // obtengo la mejor alternativa de ruta

        List<ResultadoTramoResponse> resultadoTramos = new ArrayList<>();

        for (int i = 0; i < routes.size(); i++) {
            OSRMRoute route = routes.get(i);
            //obtenemos distancia, duración y fecha actual
            Double duracion = route.getDuration();
            Double distancia = route.getDistance();

            long diaDuracion = 86400000;
            long duracion_ms = Math.round(duracion * 1000);

            Date fechaInicioEstimada = calculateFechaInicio(fechasAnteriores, diaDuracion, i);

            // fecha fin estimada fecha inicio + duracion del trayecto
            Date fechaFinEstimada = new Date(fechaInicioEstimada.getTime() + duracion_ms);


            // otener la tarifa base adecuada para el tramo según el contenedor
            TarifaBaseResponse tarifaBase = this.msCamionesAdapter.findTarifaBaseByParameters(contenedor.getPesoToneladas(), contenedor.getVolumenLts());
            // Calcular el costo estimado para el tramo según la tarifa base
            Double costoEstimado = this.calculateCostoEstimadoTramo(distancia, tarifaBase);


            Tramo tramo = new Tramo(
                    null, orden, tipoTramo, estadoTramo, pto1, pto2, costoEstimado, null,
                    tarifaBase.getTarifaBaseId(), fechaInicioEstimada, fechaFinEstimada,
                    null, null, null, depositoOrigen, depositoDestino
            );
            // creo el nuevo tramo
            ResultadoTramoResponse nuevoTramo = new ResultadoTramoResponse(tramo, distancia, duracion);
            //añado el tramo a la lista
            resultadoTramos.add(nuevoTramo);
        }
        // devuelvo la lista de posibles tramos
        return resultadoTramos;
    }

    private static Date calculateFechaInicio(List<Date> fechaAnterior, long diaDuracion, int i) {
        Date fechaInicioEstimada;
        if (fechaAnterior == null) {
            Date fechaActual = new Date();
            // fecha inicio estimada 2 días después de la petición
            fechaInicioEstimada = new Date(fechaActual.getTime() + diaDuracion * 2);
        } else {
            // fecha de inicio se estima como un día después de la fecha fin del tramo anterior
            fechaInicioEstimada = new Date(fechaAnterior.get(i).getTime() + diaDuracion);
        }
        return fechaInicioEstimada;
    }


    private Double calculateCostoEstimadoTramo(Double distanciaTramoMts, TarifaBaseResponse tarifaBase){


        Double distanciaTramoKm = distanciaTramoMts / 1000.0;

        double costoTotal = 0.0;

        costoTotal += tarifaBase.getCostoKm() * distanciaTramoKm;

        // el consumo de combustible promedio está en litros/kilometro, con esta operación se obtiene la cantidad de
        // combustible consumido en promedio.
        Double litrosConsumidos = tarifaBase.getTipoCamion().getConsumoCombustiblePromedioLts() * distanciaTramoKm;

        costoTotal += tarifaBase.getCostoLitros() * litrosConsumidos;

        return costoTotal;
    }

    private Double calculateCostoEstimadoRuta(List<Tramo> tramos, Contenedor contenedor){
        TarifaBaseResponse tarifaBase = this.msCamionesAdapter.findTarifaBaseByParameters(contenedor.getPesoToneladas(), contenedor.getVolumenLts());

       double costoTotal = 0.0;

       for (Tramo tramo : tramos) {
           costoTotal += tramo.getCostoEstimado();
       }

        Integer cantidadTramos = tramos.size();
        costoTotal += cantidadTramos * tarifaBase.getCostoGestionTramo();

        return costoTotal;
    }


}

