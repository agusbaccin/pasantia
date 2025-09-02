package com.pasantia.service.imp;

import com.pasantia.model.Tarea;
import com.pasantia.model.dtos.TareaConUsuarioDTO;
import com.pasantia.model.dtos.TareaDTO;
import com.pasantia.model.dtos.UsuarioDTO;
import com.pasantia.repository.TareaRepository;
import com.pasantia.repository.UsuarioRepository;
import com.pasantia.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TareaServiceImp implements TareaService {


    @Autowired
    private TareaRepository tareaRepository;


    @Autowired
    private UsuarioRepository usuarioRepository;


    @Override
    public TareaDTO crearTarea(TareaDTO tareaDTO) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(tareaDTO.getTitulo());
        tarea.setDescripcion(tareaDTO.getDescripcion());
        tarea.setFechaCreacion(LocalDate.now());
        tarea.setFechaVencimiento(tareaDTO.getFechaVencimiento());
        tarea.setUsuario(usuarioRepository.findById(tareaDTO.getUsuarioId()).orElse(null));
        tarea = tareaRepository.save(tarea);
        return convertToDTO(tarea);
    }


    @Override
    public TareaDTO obtenerTareaPorId(Long id) {
        return tareaRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }


    @Override
    public List<TareaDTO> obtenerTodasLasTareas() {
        return tareaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public List<TareaDTO> obtenerTareasPorUsuarioId(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            return null;
        }
        return tareaRepository.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public TareaDTO actualizarTarea(Long id, TareaDTO tareaDTO) {
        if (tareaRepository.existsById(id)) {
            Tarea tarea = tareaRepository.findById(id).get();
            tarea.setTitulo(tareaDTO.getTitulo());
            tarea.setDescripcion(tareaDTO.getDescripcion());
            tarea.setFechaVencimiento(tareaDTO.getFechaVencimiento());
            tarea.setUsuario(usuarioRepository.findById(tareaDTO.getUsuarioId()).orElse(null));
            tarea = tareaRepository.save(tarea);
            return convertToDTO(tarea);
        }
        return null;
    }


    @Override
    public boolean eliminarTarea(Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id);
            return true;
        }
        return false;
    }


    private TareaDTO convertToDTO(Tarea tarea) {
        return new TareaDTO(
                tarea.getId(),
                tarea.getUsuario().getId(),
                tarea.getTitulo(),
                tarea.getFechaCreacion(),
                tarea.getFechaVencimiento(),
                tarea.getDescripcion()
        );
    }


    @Override
    public List<TareaConUsuarioDTO> obtenerTareasConUsuarios() {
        List<Tarea> tareas = tareaRepository.findAll();
        return tareas.stream()
                .map(tarea -> new TareaConUsuarioDTO(
                        tarea.getId(),
                        tarea.getTitulo(),
                        tarea.getFechaCreacion(),
                        tarea.getFechaVencimiento(),
                        tarea.getDescripcion(),
                        new UsuarioDTO(
                                tarea.getUsuario().getId(),
                                tarea.getUsuario().getNombre(),
                                tarea.getUsuario().getApellido(),
                                tarea.getUsuario().getEmail(),
                                tarea.getUsuario().getUsername(),
                                tarea.getUsuario().getFechaCreacion(),
                                tarea.getUsuario().isActivo(),
                                tarea.getUsuario().getDni(),
                                tarea.getUsuario().getRol(),
                                tarea.getUsuario().getPassword()
                        )
                ))
                .collect(Collectors.toList());
    }
}