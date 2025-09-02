package com.pasantia.model.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarUsuarioDTO {
    private String nombre;
    private String apellido;
    private String email;
    private String username;
    private boolean activo;
    private String dni;
    private String role;
}