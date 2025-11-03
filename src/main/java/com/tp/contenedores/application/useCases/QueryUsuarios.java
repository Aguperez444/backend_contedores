package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IUsuarioRepository;
import com.tp.contenedores.domain.models.Usuario;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QueryUsuarios {

    private final IUsuarioRepository usuarioRepository;

    public QueryUsuarios(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> getAll() {
        return usuarioRepository.findAll();
    }


    @Transactional(readOnly = true)
    public List<Usuario> getByName(String nombre) {
        return usuarioRepository.findByNombre(nombre);
    }

}
