package com.tp.contenedores;

import com.tp.contenedores.infrastructure.database.JPAHibernate.repositories.UsuarioRepositoryImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ContenedoresApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContenedoresApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(UsuarioRepositoryImpl usuarioRepository) {
        return (args) -> {
            System.out.println(usuarioRepository.findAll());
        };
    }

}
