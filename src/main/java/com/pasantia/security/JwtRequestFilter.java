package com.pasantia.security;

import com.pasantia.service.imp.UsuarioServiceImp;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;


@Component
public class JwtRequestFilter extends OncePerRequestFilter {


    @Autowired
    private UsuarioServiceImp usuarioServiceImp;


    @Autowired
    private JwtUtil jwtUtil;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {


        final String authorizationHeader = request.getHeader("Authorization");
        String username = null;
        String jwt = null;


        try {
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                jwt = authorizationHeader.substring(7);
                username = jwtUtil.extractUsername(jwt);
            }


            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = usuarioServiceImp.loadUserByUsername(username);


                // Extraer el rol del token
                String role = jwtUtil.extractRole(jwt);


                // Crear un token de autenticación con el rol
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, List.of(() -> role));


                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));


                // Establecer el contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }


            chain.doFilter(request, response);


        } catch (Exception e) {
            // Manejar excepciones como token expirado o inválido
            handleErrorResponse(response, e.getMessage());
        }
    }


    // Metodo para responder con un mensaje de error JSON
    private void handleErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 Unauthorized
        response.setContentType("application/json");
        response.getWriter().write("{ \"error\": \"" + "Token inválido o expirado." + "\" }");
    }
}