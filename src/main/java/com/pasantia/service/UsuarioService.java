package com.pasantia.service;

import com.pasantia.model.Usuario;
import com.pasantia.model.dtos.ActualizarPasswordDTO;
import com.pasantia.model.dtos.ActualizarUsuarioDTO;
import com.pasantia.model.dtos.UsuarioConTareasDTO;
import java.util.List;


public interface UsuarioService {


    Object crearUsuario(Usuario usuario);


    Usuario obtenerUsuarioPorId(Long id);


    List<Usuario> obtenerTodosUsuarios();


    // Metodo para actualizar datos del usuario excepto la contraseña
    Usuario actualizarUsuario(Long id, ActualizarUsuarioDTO usuarioDto);


    // Metodo para actualizar solo la contraseña del usuario
    Usuario actualizarPassword(Long id, ActualizarPasswordDTO passwordDto);


    String eliminarUsuario(Long id);


    List<UsuarioConTareasDTO> obtenerUsuariosConTareas();
}