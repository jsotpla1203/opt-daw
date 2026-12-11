package com.simulacro4.simulacro4.repositories;

import com.simulacro4.simulacro4.models.Alquiler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {

    List<Alquiler> findByUsuarioIdOrderByFechaInicioDesc(Long id);

    List<Alquiler> id(Long id);

    List<Alquiler> id(Long id);
}
