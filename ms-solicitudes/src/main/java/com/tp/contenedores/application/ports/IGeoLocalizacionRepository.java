package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.GeoLocalizacion;

public interface IGeoLocalizacionRepository {
    GeoLocalizacion createNew(GeoLocalizacion geoLocalizacion);
    GeoLocalizacion update(GeoLocalizacion geoLocalizacion);
    void delete(GeoLocalizacion geoLocalizacion);
}
