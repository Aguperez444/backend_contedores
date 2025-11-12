package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.domain.models.Cliente;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.ClienteMapper;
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
public class ClienteRepositoryImpl implements IClienteRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Cliente> findById(Integer id) {
        ClienteORM orm = em.find(ClienteORM.class, id);
        return Optional.ofNullable(orm).map(ClienteMapper::toDomain);
    }

    @Override
    public List<Cliente> findByNombre(String nombre) {
        var query = em.createQuery("""
                SELECT c FROM ClienteORM c
                WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
                """, ClienteORM.class);
        query.setParameter("nombre", nombre);

        List<ClienteORM> result = query.getResultList();

        return result.stream()
                .map(ClienteMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Cliente createNew(Cliente cliente) {
        ClienteORM orm = ClienteMapper.toORM(cliente);
        em.persist(orm);
        em.flush();
        return ClienteMapper.toDomain(orm);
    }

    @Override
    public List<Cliente> findAll() {
        var result = em.createQuery("SELECT u FROM ClienteORM u", ClienteORM.class)
                .getResultList();
        return result.stream()
                .map(ClienteMapper::toDomain)
                .collect(Collectors.toList());
    }
}
