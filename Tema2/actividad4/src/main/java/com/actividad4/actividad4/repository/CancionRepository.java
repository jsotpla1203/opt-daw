package com.actividad4.actividad4.repository;

import com.actividad4.actividad4.model.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CancionRepository extends JpaRepository<Cancion, Long> {

    List<Cancion> findAllByDuracion(Long duracion);
}
