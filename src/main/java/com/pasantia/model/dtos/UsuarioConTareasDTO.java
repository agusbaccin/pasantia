package com.pasantia.model.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;


@Data
@AllArgsConstructor
public class UsuarioConTareasDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String username;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCreacion;
    private boolean activo;
    private String dni;
    private List<TareaDTO> tareas;
}