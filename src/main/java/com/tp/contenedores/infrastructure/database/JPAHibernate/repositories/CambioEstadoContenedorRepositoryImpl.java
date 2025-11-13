package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.ICambioEstadoContenedorRepository;
import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.CambioEstadoContenedorMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.CambioEstadoContenedorORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class CambioEstadoContenedorRepositoryImpl implements ICambioEstadoContenedorRepository {

    @PersistenceContext
    private EntityManager em;


    @Override
    public Optional<CambioEstadoContenedor> findById(Integer id) {
        CambioEstadoContenedorORM orm = em.find(CambioEstadoContenedorORM.class, id);
        return Optional.ofNullable(orm).map(CambioEstadoContenedorMapper::toDomain);
    }

    @Override
    public List<CambioEstadoContenedor> findByEstadoContenedor(EstadoContenedor estadoContenedor) {
        var query = em.createQuery("""
        SELECT ce FROM CambioEstadoContenedorORM ce WHERE
         ce.estadoContenedor = :estadoContenedor
        """, CambioEstadoContenedorORM.class);
        query.setParameter("estadoContenedor", estadoContenedor);

        List<CambioEstadoContenedorORM> result = query.getResultList();

        return result.stream()
                .map(CambioEstadoContenedorMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public CambioEstadoContenedor createNew(CambioEstadoContenedor cambioEstadoContenedor) {
        CambioEstadoContenedorORM orm = CambioEstadoContenedorMapper.toORM(cambioEstadoContenedor);
        em.persist(orm);
        em.flush();
        return CambioEstadoContenedorMapper.toDomain(orm);
    }

    @Override
    public CambioEstadoContenedor update(CambioEstadoContenedor cambioEstadoContenedor) {
        CambioEstadoContenedorORM orm = CambioEstadoContenedorMapper.toORM(cambioEstadoContenedor);
        em.merge(orm);
        em.flush();
        return CambioEstadoContenedorMapper.toDomain(orm);
    }

    @Override
    public void delete(CambioEstadoContenedor cambioEstadoContenedor) {
        CambioEstadoContenedorORM orm = CambioEstadoContenedorMapper.toORM(cambioEstadoContenedor);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<CambioEstadoContenedor> findAll() {
        var result = em.createQuery("SELECT c FROM CambioEstadoContenedorORM c", CambioEstadoContenedorORM.class)
                .getResultList();
        return result.stream()
                .map(CambioEstadoContenedorMapper::toDomain)
                .collect(Collectors.toList());
    }

}
