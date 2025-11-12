package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.ICamionRepository;
import com.tp.contenedores.domain.models.Camion;
import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.CamionMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.DepositoMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CamionORM;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.DepositoORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CamionRepositoryImpl implements ICamionRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Camion> findById(Integer id) {
        CamionORM orm = em.find(CamionORM.class, id);
        return Optional.ofNullable(orm).map(CamionMapper::toDomain);
    }

    @Override
    public Camion createNew(Camion camion) {
        CamionORM orm = CamionMapper.toORM(camion);
        em.persist(orm);
        em.flush();
        return CamionMapper.toDomain(orm);
    }

    @Override
    public Camion update(Camion camion) {
        CamionORM orm = CamionMapper.toORM(camion);
        em.merge(orm);
        em.flush();
        return CamionMapper.toDomain(orm);
    }

    @Override
    public void delete(Camion camion) {
        CamionORM orm = CamionMapper.toORM(camion);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<Camion> findAll() {
        var result = em.createQuery("SELECT c FROM CamionORM c", CamionORM.class)
                .getResultList();
        return result.stream()
                .map(CamionMapper::toDomain)
                .collect(Collectors.toList());
    }
}
