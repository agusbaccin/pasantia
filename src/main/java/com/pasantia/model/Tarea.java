package com.pasantia.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tareas")
public class Tarea {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tarea_id")
    private Long id;


    @NotNull(message = "El campo usuario es obligatorio.")
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;


    @NotNull(message = "El campo titulo es obligatorio.")
    @Size(min = 1, message = "El campo titulo no puede estar vacío.")
    @Column(nullable = false)
    private String titulo;


    @NotNull(message = "El campo fecha de creacion es obligatorio.")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;


    @NotNull(message = "El campo fecha de vencimiento es obligatorio.")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;


    private String descripcion;
}

