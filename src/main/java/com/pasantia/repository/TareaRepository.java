package com.pasantia.repository;

import com.pasantia.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {


    List<Tarea> findByUsuarioId(Long usuarioId);


    @Query("SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END FROM Tarea t WHERE t.usuario.id = :usuarioId")
    boolean existsByUsuarioId(@Param("usuarioId") Long usuarioId);
}