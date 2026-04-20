package com.backend.estudiantes.repositories;

import com.backend.estudiantes.models.Role;
import com.backend.estudiantes.models.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;


    @Test
    void findByEmail_UsuarioExistente_retornarUsuario(){

        Usuario usuarioTest= new Usuario("nahuel","perea","jashirama22@gmail.com","12345", Role.ESTUDIANTE);
        repository.save(usuarioTest);
        Optional<Usuario> usuarioOpt= repository.findByEmail(usuarioTest.getEmail());

        assertTrue(usuarioOpt.isPresent(),"se espera el usuario en BD");
        Usuario encontrado= usuarioOpt.get();
        assertEquals("nahuel", encontrado.getNombre());
        assertEquals("jashirama22@gmail.com", encontrado.getEmail(),"se espera coincidencia de email");
    }





}
