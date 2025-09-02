package com.pasantia.security;

import com.pasantia.service.imp.UsuarioServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {


    private final UsuarioServiceImp usuarioServiceImp;
    private final PasswordEncoder passwordEncoder;
    private final JwtRequestFilter jwtRequestFilter;


    @Autowired
    public SecurityConfig(UsuarioServiceImp usuarioServiceImp, PasswordEncoder passwordEncoder, JwtRequestFilter jwtRequestFilter) {
        this.usuarioServiceImp = usuarioServiceImp;
        this.passwordEncoder = passwordEncoder;
        this.jwtRequestFilter = jwtRequestFilter;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Acceso permitido a todos los usuarios
                        .requestMatchers(HttpMethod.GET, "/api/v1/tareas/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/tareas/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/tareas/**").hasAnyRole("USER", "ADMIN")
                        // El metodo DELETE de tareas solo para ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/tareas/**").hasRole("ADMIN")


                        // Acceso permitido a todos los usuarios
                        .requestMatchers(HttpMethod.GET, "/api/v1/usuarios/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/usuarios/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/usuarios/**").hasAnyRole("USER", "ADMIN")
                        // El metodo DELETE de usuarios solo para ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/usuarios/**").hasRole("ADMIN")


                        // Otros endpoints generales
                        .requestMatchers("/status", "/auth/register", "/auth/login", "/auth/refresh").permitAll()
                        .anyRequest().authenticated())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS));


        // Agregar el filtro JWT antes del filtro de autenticación
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }


    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(usuarioServiceImp).passwordEncoder(passwordEncoder);
        return authenticationManagerBuilder.build();
    }
}