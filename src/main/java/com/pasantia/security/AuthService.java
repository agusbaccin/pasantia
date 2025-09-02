package com.pasantia.security;

import com.pasantia.model.Usuario;
import com.pasantia.service.imp.UsuarioServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
    @Autowired
    private UsuarioServiceImp usuarioService;


    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private AuthenticationManager authenticationManager;


    public AuthenticationResponse login(AuthenticationRequest request) {
        try {
            // Intentar autenticar al usuario
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );


            // Cargar detalles del usuario
            final UserDetails userDetails = usuarioService.loadUserByUsername(request.getUsername());


            // Obtener el rol del usuario
            String role = String.valueOf(getRoleFromUser(userDetails));


            // Generar el token JWT incluyendo el rol
            final String jwt = jwtUtil.generateToken(userDetails.getUsername(), role);


            return new AuthenticationResponse(jwt);


        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Credenciales inválidas");
        }
    }


    // Metodo para obtener el rol del usuario
    private String getRoleFromUser(UserDetails userDetails) {
        Usuario usuario = usuarioService.findByUsername(userDetails.getUsername());


        return usuario.getRol();
    }


    public boolean validateRefreshToken(String refreshToken) {
        try {
            // Verifica si el refresh token es válido
            String username = jwtUtil.extractUsername(refreshToken);
            return jwtUtil.validateToken(refreshToken, username);
        } catch (Exception e) {
            return false;
        }
    }


    // Metodo para generar un nuevo token
    public String generateNewAccessToken(String refreshToken) {
        if (validateRefreshToken(refreshToken)) {
            String username = jwtUtil.extractUsername(refreshToken);
            String role = jwtUtil.extractRole(refreshToken);  // Extrae el rol
            return jwtUtil.generateToken(username, role);     // Genera un nuevo JWT
        }
        throw new BadCredentialsException("Invalid refresh token");
    }


    // Metodo para obtener el rol del usuario por su nombre de usuario
    public String getRoleFromUsername(String username) {
        // Buscar el usuario en la base de datos utilizando el servicio de usuario
        Usuario usuario = usuarioService.findByUsername(username);
        // Retornar el rol del usuario
        return usuario.getRol();
    }
}