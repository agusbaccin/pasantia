package com.pasantia.security;

import com.pasantia.model.Usuario;
import com.pasantia.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;


@Component
public class DataLoader implements CommandLineRunner {


    @Autowired
    private UsuarioRepository usuarioRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) throws Exception {
        // Verificar si ya existe un usuario
        if (usuarioRepository.findByUsername("admin")== null) {
            // Crear el usuario admin
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setNombre("Admin");
            nuevoUsuario.setApellido("Administrador");
            nuevoUsuario.setEmail("admin@example.com");
            nuevoUsuario.setUsername("admin");
            nuevoUsuario.setPassword(passwordEncoder.encode("admin123"));
            nuevoUsuario.setRol(Role.ADMIN);
            nuevoUsuario.setFechaCreacion(LocalDate.now());
            nuevoUsuario.setActivo(true);
            nuevoUsuario.setDni("12345678");


            usuarioRepository.save(nuevoUsuario);
            System.out.println("Usuario admin creado: " + nuevoUsuario.getUsername());
        } else {
            System.out.println("El usuario admin ya existe.");
        }
    }
}