package com.tp.contenedores.domain.service;

import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SeleccionDepositos {

    // Distancia Haversine en metros
    public static double haversine(GeoLocalizacion a, GeoLocalizacion b) {
        final double R = 6371000;
        double dLat = Math.toRadians(b.getLatitud() - a.getLatitud());
        double dLon = Math.toRadians(b.getLongitud() - a.getLongitud());
        double lat1 = Math.toRadians(a.getLatitud());
        double lat2 = Math.toRadians(b.getLatitud());

        double h = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        return 2 * R * Math.asin(Math.sqrt(h));
    }

    // Distancia de un GeoLocalizacion C al segmento A → B
    public static double distanciaGeoLocalizacionASegmento(GeoLocalizacion A, GeoLocalizacion B, GeoLocalizacion C) {
        double xA = A.getLongitud(), yA = A.getLatitud();
        double xB = B.getLongitud(), yB = B.getLatitud();
        double xC = C.getLongitud(), yC = C.getLatitud();

        double ABx = xB - xA;
        double ABy = yB - yA;
        double ACx = xC - xA;
        double ACy = yC - yA;

        double AB_len2 = ABx * ABx + ABy * ABy;

        // proteger casos donde origen y destino están MUY cerca
        if (AB_len2 == 0) {
            return haversine(A, C);
        }

        double t = (ACx * ABx + ACy * ABy) / AB_len2;

        t = Math.max(0, Math.min(1, t));

        GeoLocalizacion proy = new GeoLocalizacion(
                null,
                yA + t * ABy,
                xA + t * ABx
        );

        return haversine(C, proy);
    }

    // Selección real de depósitos según distancia al trayecto
    public static List<Deposito> seleccionarDepositos(
            GeoLocalizacion origen,
            GeoLocalizacion destino,
            List<Deposito> depositos
    ) {
        return depositos.stream()
                .sorted(Comparator.comparingDouble(d -> {
                    GeoLocalizacion p = d.getLocalizacion();
                    return distanciaGeoLocalizacionASegmento(origen, destino, p);
                }))
                .collect(Collectors.toList());
    }
}

