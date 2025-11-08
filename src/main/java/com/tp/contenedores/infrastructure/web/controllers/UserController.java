package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.application.useCases.QueryUsuarios;
import com.tp.contenedores.domain.models.Usuario;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user") // Prefijo común para todos los endpoints de este controlador
public class UserController {

    private final QueryUsuarios queryUsuarios;

    public UserController(QueryUsuarios queryUsuarios) {
        this.queryUsuarios = queryUsuarios;
    }

    @GetMapping // GET http://localhost:3000/api/user
    public List<Usuario> getAllUsers() {
        return queryUsuarios.getAll();
    }


    @GetMapping("/search")   // GET http://localhost:3000/api/user/search?nombre=...
    public List<Usuario> searchByNombre(@RequestParam String nombre) {
        return queryUsuarios.getByName(nombre); // implementa la búsqueda (ideal: ignore case, contains)
    }


}