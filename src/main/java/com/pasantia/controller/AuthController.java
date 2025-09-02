package com.pasantia.controller;

import com.pasantia.model.Usuario;
import com.pasantia.security.*;
import com.pasantia.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "http://localhost:3000", methods = {RequestMethod.POST})
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;


    @Autowired
    private UsuarioService usuarioService;


    @Autowired
    private JwtUtil jwtUtil;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario usuario) {
        Object resultado = usuarioService.crearUsuario(usuario);


        if (resultado instanceof List) {
            List<String> errores = (List<String>) resultado;
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }
        return ResponseEntity.status(HttpStatus.OK).body(resultado);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthenticationRequest request) {
        try {
            AuthenticationResponse authResponse = authService.login(request);
            String refreshToken = jwtUtil.generateRefreshToken(request.getUsername());
            return ResponseEntity.ok(new AuthResponseWithRefresh(authResponse.getJwt(), refreshToken));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }


    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
        try {
            String username = jwtUtil.extractUsername(request.getRefreshToken());


            // Validar el refresh token
            if (username != null && authService.validateRefreshToken(request.getRefreshToken())) {
                // Obtener el rol del usuario
                String role = authService.getRoleFromUsername(username); // Metodo para obtener el rol del usuario


                // Generar un nuevo JWT
                String newJwt = jwtUtil.generateToken(username, role);


                return ResponseEntity.ok(new AuthenticationResponse(newJwt));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token inválido o expirado");
        }
        return null;
    }
}