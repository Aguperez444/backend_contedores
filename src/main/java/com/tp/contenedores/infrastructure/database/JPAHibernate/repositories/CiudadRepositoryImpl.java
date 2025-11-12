package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.CiudadMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.ClienteMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CiudadORM;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.ClienteORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class CiudadRepositoryImpl implements ICiudadRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Ciudad createNew(Ciudad ciudad) {
        CiudadORM orm = CiudadMapper.toORM(ciudad);
        em.persist(orm);
        em.flush();
        return CiudadMapper.toDomain(orm);
    }

    @Override
    public Optional<Ciudad> findById(Integer id) {
        CiudadORM orm = em.find(CiudadORM.class, id);
        return Optional.ofNullable(orm).map(CiudadMapper::toDomain);
    }


    @Override
    public List<Ciudad> findAll() {
        var result = em.createQuery("SELECT c FROM CiudadORM c", CiudadORM.class)
                .getResultList();
        return result.stream()
                .map(CiudadMapper::toDomain)
                .collect(Collectors.toList());
    }
}
