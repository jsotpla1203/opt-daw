package com.simulacro2.simulacro2.repository;

import com.simulacro2.simulacro2.model.Captura;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CapturaRepository extends JpaRepository<Captura, Long> {

    List<Captura> findByEntrenadorId(Long entrenadorId);
    Long countByEntrenadorId(Long entrenadorId);

}
