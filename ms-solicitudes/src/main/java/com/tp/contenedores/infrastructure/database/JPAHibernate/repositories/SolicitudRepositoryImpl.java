package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;



import com.tp.contenedores.application.ports.ISolicitudRepository;

import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.*;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class SolicitudRepositoryImpl implements ISolicitudRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Solicitud> findById(Integer id) {
        SolicitudORM orm = em.find(SolicitudORM.class, id);
        return Optional.ofNullable(orm).map(SolicitudMapper::toDomain);
    }

    @Override
    public Solicitud createNew(Solicitud Solicitud) {
        SolicitudORM orm = SolicitudMapper.toORM(Solicitud);
        em.persist(orm);
        em.flush();
        return SolicitudMapper.toDomain(orm);
    }

    /*
    @Override
    public Solicitud update(Solicitud Solicitud) {
        // Buscar la solicitud existente en la base de datos
        SolicitudORM existingOrm = em.find(SolicitudORM.class, Solicitud.getSolicitudId());
        if (existingOrm == null) {
            throw new SolicitudNotFoundException(Solicitud.getSolicitudId());
        }
        // Convertir el domain a ORM
        SolicitudORM newOrm = SolicitudMapper.toORM(Solicitud);

        // Actualizar los campos de la solicitud existente
        existingOrm.setRuta(newOrm.getRuta());
        existingOrm.setCostoEstimado(newOrm.getCostoEstimado());
        existingOrm.setCostoReal(newOrm.getCostoReal());
        existingOrm.setTiempoEstimado(newOrm.getTiempoEstimado());
        existingOrm.setTiempoReal(newOrm.getTiempoReal());

        // Merge de la entidad existente (con cascade, persistirá la ruta y tramos)
        SolicitudORM merged = em.merge(existingOrm);
        em.flush();
        return SolicitudMapper.toDomain(merged);
    }
    */

    @Override
    public Solicitud update(Solicitud Solicitud) {
        // Buscar la solicitud existente en la base de datos
        SolicitudORM solicitudORM = em.find(SolicitudORM.class, Solicitud.getSolicitudId());
        if (solicitudORM == null) {
            throw new SolicitudNotFoundException(Solicitud.getSolicitudId());
        }

        // Actualizar campos simples
        solicitudORM.setCostoEstimado(Solicitud.getCostoEstimado());
        solicitudORM.setCostoReal(Solicitud.getCostoReal());
        solicitudORM.setTiempoEstimado(Solicitud.getTiempoEstimado());
        solicitudORM.setTiempoReal(Solicitud.getTiempoReal());

        // Si hay una ruta nueva, procesarla correctamente
        if (Solicitud.getRuta() != null) {

            // Crear nueva ruta y cargar entidades relacionadas desde la BD
            RutaORM nuevaRuta = new RutaORM();
            nuevaRuta.setCostoReal(Solicitud.getRuta().getCostoReal());
            nuevaRuta.setCantidadTramos(Solicitud.getRuta().getCantidadTramos());
            nuevaRuta.setCantidadDepositos(Solicitud.getRuta().getCantidadDepositos());

            GeoLocalizacionORM geoLocalizacionOrigen = GeoLocalizacionMapper.toORM(Solicitud.getRuta().getLocalizacionOrigen());
            nuevaRuta.setLocalizacionOrigen(geoLocalizacionOrigen);
            nuevaRuta.setCalleOrigen(Solicitud.getRuta().getCalleOrigen());
            nuevaRuta.setAlturaOrigen(Solicitud.getRuta().getAlturaOrigen());

            CiudadORM ciudadOrigen = em.find(CiudadORM.class, Solicitud.getRuta().getCiudadOrigen().getCiudadId());
            nuevaRuta.setCiudadOrigen(ciudadOrigen);

            GeoLocalizacionORM geoLocalizacionDestino = GeoLocalizacionMapper.toORM(Solicitud.getRuta().getLocalizacionDestino());
            nuevaRuta.setLocalizacionDestino(geoLocalizacionDestino);
            nuevaRuta.setCalleDestino(Solicitud.getRuta().getCalleDestino());
            nuevaRuta.setAlturaDestino(Solicitud.getRuta().getAlturaDestino());

            CiudadORM ciudadDestino = em.find(CiudadORM.class, Solicitud.getRuta().getCiudadDestino().getCiudadId());
            nuevaRuta.setCiudadDestino(ciudadDestino);
            //tramos más abajo
            nuevaRuta.setDistancia(Solicitud.getRuta().getDistancia());
            nuevaRuta.setTiempoEstimado(Solicitud.getRuta().getTiempoEstimado());
            nuevaRuta.setTiempoReal(Solicitud.getRuta().getTiempoReal());
            nuevaRuta.setCostoEstimado(Solicitud.getRuta().getCostoEstimado());
            nuevaRuta.setCostoReal(Solicitud.getRuta().getCostoReal());

            // Procesar tramos
            if (Solicitud.getRuta().getTramos() != null) {
                List<TramoORM> tramosORM = new ArrayList<>();
                for (var tramo : Solicitud.getRuta().getTramos()) {
                    // mapeo el domain contra un ORM
                    TramoORM tramoORM = TramoMapper.toORM(tramo);

                    if (tramo.getDepositoOrigen() != null){
                        DepositoORM depositoOrigen = em.find(DepositoORM.class, tramo.getDepositoOrigen().getDepositoId());
                        tramoORM.setDepositoOrigen(depositoOrigen);
                    }
                    if (tramo.getDepositoDestino() != null){
                        DepositoORM depositoDestino = em.find(DepositoORM.class, tramo.getDepositoDestino().getDepositoId());
                        tramoORM.setDepositoDestino(depositoDestino);
                    }
                    tramosORM.add(tramoORM);
                }
                nuevaRuta.setTramos(tramosORM);
            }

            solicitudORM.setRuta(nuevaRuta);

        }

        // Merge y flush
        SolicitudORM merged = em.merge(solicitudORM);
        em.flush();
        return SolicitudMapper.toDomain(merged);
    }

    @Override
    public List<Solicitud> findAll() {
        var result = em.createQuery("SELECT s FROM SolicitudORM s", SolicitudORM.class)
                .getResultList();
        return result.stream()
                .map(SolicitudMapper::toDomain)
                .collect(Collectors.toList());
    }
}
