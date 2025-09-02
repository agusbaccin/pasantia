package com.pasantia.controller;

import com.pasantia.model.Usuario;
import com.pasantia.model.dtos.ActualizarPasswordDTO;
import com.pasantia.model.dtos.ActualizarUsuarioDTO;
import com.pasantia.model.dtos.UsuarioConTareasDTO;
import com.pasantia.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;


@RestController
@RequestMapping("/api/v1/usuarios")
@CrossOrigin(origins = "http://localhost:3000", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class UsuarioController {


    @Autowired
    private UsuarioService usuarioService;


    @Operation(summary = "Crear un nuevo usuario", description = "Crea un nuevo usuario en el sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario creado exitosamente", content = @Content(schema = @Schema(implementation = Usuario.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    @PostMapping
    public ResponseEntity<?> crearUsuario(@RequestBody @Parameter(description = "Información del usuario a crear", required = true) Usuario usuario) {
        Object resultado = usuarioService.crearUsuario(usuario);


        if (resultado instanceof List) {
            List<String> errores = (List<String>) resultado;
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }
        return ResponseEntity.status(HttpStatus.OK).body(resultado);
    }


    @Operation(summary = "Obtener usuario por ID", description = "Obtiene los detalles de un usuario específico por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario encontrado", content = @Content(schema = @Schema(implementation = Usuario.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(
            @PathVariable @Parameter(description = "ID del usuario a obtener", required = true) Long id) {
        Usuario usuario = usuarioService.obtenerUsuarioPorId(id);
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Obtener todos los usuarios", description = "Obtiene una lista de todos los usuarios en el sistema.")
    @ApiResponse(responseCode = "200", description = "Lista de usuarios encontrada", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodosUsuarios() {
        return ResponseEntity.ok(usuarioService.obtenerTodosUsuarios());
    }


    @Operation(summary = "Actualizar usuario", description = "Actualiza un usuario existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario actualizado exitosamente", content = @Content(schema = @Schema(implementation = Usuario.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(
            @PathVariable @Parameter(description = "ID del usuario a actualizar", required = true) Long id,
            @RequestBody @Parameter(description = "Información actualizada del usuario", required = true) ActualizarUsuarioDTO usuarioDto) {
        Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioDto);
        return usuarioActualizado != null ? ResponseEntity.ok(usuarioActualizado) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Actualizar contraseña", description = "Actualiza la contraseña de un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contraseña actualizada exitosamente", content = @Content(schema = @Schema(implementation = Usuario.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{id}/password")
    public ResponseEntity<Usuario> actualizarPassword(
            @PathVariable @Parameter(description = "ID del usuario", required = true) Long id,
            @RequestBody @Parameter(description = "Nueva contraseña", required = true) ActualizarPasswordDTO passwordDto) {
        Usuario usuarioActualizado = usuarioService.actualizarPassword(id, passwordDto);
        return usuarioActualizado != null ? ResponseEntity.ok(usuarioActualizado) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario existente por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario eliminado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(
            @PathVariable @Parameter(description = "ID del usuario a eliminar", required = true) Long id) {
        try {
            return ResponseEntity.ok(usuarioService.eliminarUsuario(id));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    @Operation(summary = "Obtener usuarios con tareas", description = "Obtiene una lista de usuarios junto con sus tareas asociadas.")
    @ApiResponse(responseCode = "200", description = "Lista de usuarios con tareas encontrada", content = @Content(schema = @Schema(implementation = UsuarioConTareasDTO.class)))
    @GetMapping("/con-tareas")
    public ResponseEntity<List<UsuarioConTareasDTO>> obtenerUsuariosConTareas() {
        return ResponseEntity.ok(usuarioService.obtenerUsuariosConTareas());
    }
}