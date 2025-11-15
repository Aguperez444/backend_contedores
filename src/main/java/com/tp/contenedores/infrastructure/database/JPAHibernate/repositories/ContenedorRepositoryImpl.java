package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.domain.exceptions.ContenedorNotFoundException;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.ContenedorMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.ContenedorORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Transactional
@Repository
public class ContenedorRepositoryImpl implements IContenedorRepository {

    @PersistenceContext
    private EntityManager em;


    @Override
    public Optional<Contenedor> findById(Integer id) {
        ContenedorORM orm = em.find(ContenedorORM.class, id);
        return Optional.ofNullable(orm).map(ContenedorMapper::toDomain);
    }

    @Override
    public Contenedor createNew(Contenedor contenedor) {
        ContenedorORM orm = ContenedorMapper.toORM(contenedor);
        em.persist(orm);
        em.flush();
        return ContenedorMapper.toDomain(orm);
    }

    @Override
    public Contenedor update(Contenedor contenedor) {
        ContenedorORM orm = ContenedorMapper.toORM(contenedor);
        em.merge(orm);
        em.flush();
        return ContenedorMapper.toDomain(orm);
    }

    @Override
    public void deleteById(Integer id) {
        ContenedorORM orm = em.find(ContenedorORM.class, id);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<Contenedor> findAll() {
        var result = em.createQuery("SELECT c FROM ContenedorORM c", ContenedorORM.class)
                .getResultList();
        return result.stream()
                .map(ContenedorMapper::toDomain)
                .collect(Collectors.toList());
    }
}
