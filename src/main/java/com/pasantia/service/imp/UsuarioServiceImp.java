package com.pasantia.service.imp;

import com.pasantia.model.Usuario;
import com.pasantia.model.dtos.ActualizarPasswordDTO;
import com.pasantia.model.dtos.ActualizarUsuarioDTO;
import com.pasantia.model.dtos.TareaDTO;
import com.pasantia.model.dtos.UsuarioConTareasDTO;
import com.pasantia.repository.TareaRepository;
import com.pasantia.repository.UsuarioRepository;
import com.pasantia.security.Role;
import com.pasantia.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class UsuarioServiceImp implements UsuarioService, UserDetailsService {


    private final UsuarioRepository usuarioRepository;
    private final TareaRepository tareaRepository;
    private final PasswordEncoder passwordEncoder;


    @Autowired
    public UsuarioServiceImp(UsuarioRepository usuarioRepository, TareaRepository tareaRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.tareaRepository = tareaRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username);
        if (usuario == null) {
            throw new UsernameNotFoundException("User not found");
        }


        return new org.springframework.security.core.userdetails.User(
                usuario.getUsername(),
                usuario.getPassword(),
                AuthorityUtils.createAuthorityList(usuario.getRol())
        );
    }


    public Usuario findByUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }


    @Override
    public Object crearUsuario(Usuario usuario) {
        List<String> errores = new ArrayList<>();


        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            errores.add("El email ya está en uso.");
        }
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            errores.add("El nombre de usuario ya está en uso.");
        }
        if (usuarioRepository.existsByDni(usuario.getDni())) {
            errores.add("El DNI ya está en uso.");
        }


        if (!errores.isEmpty()) {
            return errores;
        }


        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDate.now());
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setRol(Role.USER);
        return usuarioRepository.save(usuario);
    }


    @Override
    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }


    @Override
    public List<Usuario> obtenerTodosUsuarios() {
        return usuarioRepository.findAll();
    }


    // Metodo para actualizar datos del usuario excepto la contraseña
    @Override
    public Usuario actualizarUsuario(Long id, ActualizarUsuarioDTO usuarioDto) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(usuarioDto.getNombre());
            usuario.setApellido(usuarioDto.getApellido());
            usuario.setEmail(usuarioDto.getEmail());
            usuario.setUsername(usuarioDto.getUsername());
            usuario.setActivo(usuarioDto.isActivo());
            usuario.setDni(usuarioDto.getDni());


            // Convertir el rol de String a Enum antes de asignarlo
            if (usuarioDto.getRole() != null) {
                usuario.setRol(Role.valueOf(usuarioDto.getRole().toUpperCase()));
            }


            return usuarioRepository.save(usuario);
        }).orElse(null);
    }


    // Metodo para actualizar solo la contraseña del usuario
    @Override
    public Usuario actualizarPassword(Long id, ActualizarPasswordDTO passwordDto) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setPassword(passwordEncoder.encode(passwordDto.getPassword()));
            return usuarioRepository.save(usuario);
        }).orElse(null);
    }


    @Override
    public String eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalStateException("Usuario no encontrado.");
        }


        if (tareaRepository.existsByUsuarioId(id)) {
            throw new IllegalStateException("El usuario tiene tareas asociadas. Debe eliminar las tareas o reasignarlas antes de eliminar el usuario.");
        }


        usuarioRepository.deleteById(id);
        return "Usuario eliminado exitosamente.";
    }


    @Override
    public List<UsuarioConTareasDTO> obtenerUsuariosConTareas() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream()
                .map(usuario -> new UsuarioConTareasDTO(
                        usuario.getId(),
                        usuario.getNombre(),
                        usuario.getApellido(),
                        usuario.getEmail(),
                        usuario.getUsername(),
                        usuario.getFechaCreacion(),
                        usuario.isActivo(),
                        usuario.getDni(),
                        tareaRepository.findByUsuarioId(usuario.getId()).stream()
                                .map(tarea -> new TareaDTO(
                                        tarea.getId(),
                                        tarea.getUsuario().getId(),
                                        tarea.getTitulo(),
                                        tarea.getFechaCreacion(),
                                        tarea.getFechaVencimiento(),
                                        tarea.getDescripcion()
                                ))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }
}