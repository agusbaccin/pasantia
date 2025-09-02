package com.pasantia.model;

import com.pasantia.security.Role;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Long id;


    @NotNull(message = "El campo nombre es obligatorio.")
    @Size(min = 1, message = "El campo nombre no puede estar vacío.")
    @Column(nullable = false)
    private String nombre;


    @NotNull(message = "El campo apellido es obligatorio.")
    @Size(min = 1, message = "El campo apellido no puede estar vacío.")
    @Column(nullable = false)
    private String apellido;


    @NotNull(message = "El campo email es obligatorio.")
    @Email(message = "El email debe ser válido.")
    @Column(nullable = false, unique = true)
    private String email;


    @NotNull(message = "El campo nombre de usuario es obligatorio.")
    @Size(min = 1, message = "El campo username no puede estar vacío.")
    @Column(nullable = false, unique = true)
    private String username;


    @NotNull(message = "El campo fecha de creacion es obligatorio.")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;


    @NotNull(message = "El campo activo es obligatorio.")
    @Column(nullable = false)
    private boolean activo;


    @NotNull(message = "El campo DNI es obligatorio.")
    @Size(min = 1, message = "El campo DNI no puede estar vacío.")
    @Column(nullable = false, unique = true)
    private String dni;


    @NotNull(message = "El campo password es obligatorio.")
    @Size(min = 1, message = "El campo password no puede estar vacío.")
    @Column(nullable = false)
    private String password;


    @Setter
    @Enumerated(EnumType.STRING)
    private Role rol;


    public String getRol() {
        return rol != null ? rol.name() : null;
    }
}