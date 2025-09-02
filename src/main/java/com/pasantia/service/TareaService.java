package com.pasantia.service;

import com.pasantia.model.dtos.TareaConUsuarioDTO;
import com.pasantia.model.dtos.TareaDTO;
import java.util.List;


public interface TareaService {


    TareaDTO crearTarea(TareaDTO tareaDTO);


    TareaDTO obtenerTareaPorId(Long id);


    List<TareaDTO> obtenerTodasLasTareas();


    List<TareaDTO> obtenerTareasPorUsuarioId(Long usuarioId);


    TareaDTO actualizarTarea(Long id, TareaDTO tareaDTO);


    boolean eliminarTarea(Long id);


    List<TareaConUsuarioDTO> obtenerTareasConUsuarios();
}