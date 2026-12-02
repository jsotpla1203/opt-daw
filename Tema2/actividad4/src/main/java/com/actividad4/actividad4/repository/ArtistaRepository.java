package com.actividad4.actividad4.repository;

import com.actividad4.actividad4.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    List<Artista> findAllArtistaByPaisIgnoreCase(String pais);

}
