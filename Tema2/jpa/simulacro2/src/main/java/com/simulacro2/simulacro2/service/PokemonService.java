package com.simulacro2.simulacro2.service;

import com.simulacro2.simulacro2.enums.Tipo;
import com.simulacro2.simulacro2.model.Pokemon;
import com.simulacro2.simulacro2.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    public List<Pokemon> tipo(Tipo tipo){
       return pokemonRepository.findByTipo(tipo);
    }
}
