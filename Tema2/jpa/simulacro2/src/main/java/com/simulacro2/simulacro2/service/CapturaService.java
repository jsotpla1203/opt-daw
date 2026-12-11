package com.simulacro2.simulacro2.service;

import com.simulacro2.simulacro2.dto.CapturaRequestDto;
import com.simulacro2.simulacro2.dto.CapturaResponseDto;
import com.simulacro2.simulacro2.exception.LimiteCapturasException;
import com.simulacro2.simulacro2.exception.RecursoNoEncontradoException;
import com.simulacro2.simulacro2.model.Captura;
import com.simulacro2.simulacro2.model.Entrenador;
import com.simulacro2.simulacro2.model.Pokemon;
import com.simulacro2.simulacro2.repository.CapturaRepository;
import com.simulacro2.simulacro2.repository.EntrenadorRepository;
import com.simulacro2.simulacro2.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CapturaService {

    @Autowired
    private CapturaRepository capturaRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private PokemonRepository pokemonRepository;

    private static final int MAX_CAPTURAS = 6;

    public CapturaResponseDto registrar(CapturaRequestDto datos){
        Pokemon pokemon = pokemonRepository.findById(datos.getPokemonId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado al pokemon con id " + datos.getPokemonId()));

        Entrenador entrenador = entrenadorRepository.findById(datos.getEntrenadorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado el entrenador con el id " + datos.getEntrenadorId()));

        if (capturaRepository.countByEntrenadorId(datos.getEntrenadorId()) >= MAX_CAPTURAS){
            throw new LimiteCapturasException("El entrenador ya tiene seis capturas");
        }

        Captura captura = new Captura();
        captura.setEntrenador(entrenador);
        captura.setFechaCaptura(LocalDateTime.now());
        captura.setMote(datos.getMote());
        captura.setPokemon(pokemon);

        return pasarDto(capturaRepository.save(captura));

    }

    public List<CapturaResponseDto> capturas(Long id){

        if (!entrenadorRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No hay un entrenador con el id " + id);
        }

        List<CapturaResponseDto> capturas = new ArrayList<>();

        for (Captura captura : capturaRepository.findByEntrenadorId(id)){
            capturas.add(pasarDto(captura));
        }

        return capturas;

    }

    public Long total(Long id){

        if (!entrenadorRepository.existsById(id)){
            throw new RecursoNoEncontradoException("No hay un entrenador con el id " + id);
        }

        return capturaRepository.countByEntrenadorId(id);

    }

    private CapturaResponseDto pasarDto(Captura captura){
        return new CapturaResponseDto(
                captura.getId(),
                captura.getEntrenador().getNombre(),
                captura.getPokemon().getNombre(),
                captura.getFechaCaptura(),
                captura.getMote()
        );
    }
}
