package com.pasantia.controller;

import com.pasantia.model.dtos.*;
import com.pasantia.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;


@RestController
@RequestMapping("/api/v1/tareas")
@CrossOrigin(origins = "http://localhost:3000", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class TareaController {


    @Autowired
    private TareaService tareaService;


    @Operation(summary = "Crear una nueva tarea", description = "Crea una nueva tarea en el sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarea creada exitosamente", content = @Content(schema = @Schema(implementation = TareaDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    @PostMapping
    public ResponseEntity<TareaDTO> crearTarea(
            @RequestBody @Parameter(description = "Información de la tarea a crear", required = true) TareaDTO tareaDTO) {
        return ResponseEntity.ok(tareaService.crearTarea(tareaDTO));
    }


    @Operation(summary = "Obtener tarea por ID", description = "Obtiene los detalles de una tarea específica por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarea encontrada", content = @Content(schema = @Schema(implementation = TareaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TareaDTO> obtenerTareaPorId(
            @PathVariable @Parameter(description = "ID de la tarea a obtener", required = true) Long id) {
        TareaDTO tareaDTO = tareaService.obtenerTareaPorId(id);
        return tareaDTO != null ? ResponseEntity.ok(tareaDTO) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Obtener todas las tareas", description = "Obtiene una lista de todas las tareas en el sistema.")
    @ApiResponse(responseCode = "200", description = "Lista de tareas encontrada", content = @Content(schema = @Schema(implementation = TareaDTO.class)))
    @GetMapping
    public ResponseEntity<List<TareaDTO>> obtenerTodasLasTareas() {
        return ResponseEntity.ok(tareaService.obtenerTodasLasTareas());
    }


    @Operation(summary = "Obtener tareas por ID de usuario", description = "Obtiene una lista de tareas asociadas a un usuario específico por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de tareas encontrada", content = @Content(schema = @Schema(implementation = TareaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TareaDTO>> obtenerTareasPorUsuarioId(
            @PathVariable @Parameter(description = "ID del usuario para obtener sus tareas", required = true) Long usuarioId) {
        List<TareaDTO> tareas = tareaService.obtenerTareasPorUsuarioId(usuarioId);
        return tareas != null ? ResponseEntity.ok(tareas) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Actualizar tarea", description = "Actualiza una tarea existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarea actualizada exitosamente", content = @Content(schema = @Schema(implementation = TareaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TareaDTO> actualizarTarea(
            @PathVariable @Parameter(description = "ID de la tarea a actualizar", required = true) Long id,
            @RequestBody @Parameter(description = "Información actualizada de la tarea", required = true) TareaDTO tareaDTO) {
        TareaDTO tareaActualizada = tareaService.actualizarTarea(id, tareaDTO);
        return tareaActualizada != null ? ResponseEntity.ok(tareaActualizada) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Eliminar tarea", description = "Elimina una tarea existente por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tarea eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarTarea(
            @PathVariable @Parameter(description = "ID de la tarea a eliminar", required = true) Long id) {
        boolean eliminado = tareaService.eliminarTarea(id);
        if (eliminado) {
            return ResponseEntity.ok("Tarea eliminada exitosamente.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @Operation(summary = "Obtener tareas con usuarios", description = "Obtiene una lista de tareas junto con la información del usuario asociado.")
    @ApiResponse(responseCode = "200", description = "Lista de tareas con usuarios encontrada", content = @Content(schema = @Schema(implementation = TareaConUsuarioDTO.class)))
    @GetMapping("/con-usuarios")
    public ResponseEntity<List<TareaConUsuarioDTO>> obtenerTareasConUsuarios() {
        return ResponseEntity.ok(tareaService.obtenerTareasConUsuarios());
    }
}