package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.IGeoLocalizacionRepository;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.GeoLocalizacionMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.GeoLocalizacionORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class GeoLocalizacionRepositoryImpl implements IGeoLocalizacionRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public GeoLocalizacion createNew(GeoLocalizacion geoLocalizacion) {
        GeoLocalizacionORM orm = GeoLocalizacionMapper.toORM(geoLocalizacion);
        em.persist(orm);
        em.flush();
        return GeoLocalizacionMapper.toDomain(orm);
    }

    @Override
    public GeoLocalizacion update(GeoLocalizacion geoLocalizacion) {
        GeoLocalizacionORM orm = GeoLocalizacionMapper.toORM(geoLocalizacion);
        em.merge(orm);
        em.flush();
        return GeoLocalizacionMapper.toDomain(orm);
    }

    @Override
    public void delete(GeoLocalizacion geoLocalizacion) {
        GeoLocalizacionORM orm = GeoLocalizacionMapper.toORM(geoLocalizacion);
        em.remove(orm);
        em.flush();
    }
}
