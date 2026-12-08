package com.simulacro2.simulacro2.repository;

import com.simulacro2.simulacro2.enums.Tipo;
import com.simulacro2.simulacro2.model.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    List<Pokemon> findByTipo(Tipo tipo);

}
