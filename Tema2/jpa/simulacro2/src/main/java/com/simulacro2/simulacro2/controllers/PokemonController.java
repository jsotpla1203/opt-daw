package com.simulacro2.simulacro2.controllers;

import com.simulacro2.simulacro2.enums.Tipo;
import com.simulacro2.simulacro2.model.Pokemon;
import com.simulacro2.simulacro2.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    @Autowired
    PokemonService pokemonService;

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Pokemon>> tipo(@PathVariable Tipo tipo){
        return ResponseEntity.status(HttpStatus.OK).body(pokemonService.tipo(tipo));
    }
}
