package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;


import com.tp.contenedores.application.ports.ITransportistaRepository;

import com.tp.contenedores.domain.models.Transportista;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.TransportistaMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TransportistaORM;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class TransportistaRepositoryImpl implements ITransportistaRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Transportista createNew(Transportista transportista) {
        TransportistaORM orm = TransportistaMapper.toORM(transportista);
        em.persist(orm);
        em.flush();
        return TransportistaMapper.toDomain(orm);
    }

    @Override
    public Optional<Transportista> findById(Integer id) {
        TransportistaORM orm = em.find(TransportistaORM.class, id);
        return Optional.ofNullable(orm).map(TransportistaMapper::toDomain);
    }


    @Override
    public List<Transportista> findAll() {
        var result = em.createQuery("SELECT t FROM TransportistaORM t", TransportistaORM.class)
                .getResultList();
        return result.stream()
                .map(TransportistaMapper::toDomain)
                .collect(Collectors.toList());
    }



}
