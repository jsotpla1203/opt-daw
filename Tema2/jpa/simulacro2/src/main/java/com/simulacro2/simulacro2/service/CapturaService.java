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


    public CapturaResponseDto registrarCaptura(CapturaRequestDto capturaRequestDto){

        Entrenador entrenador = entrenadorRepository.findById(capturaRequestDto.getEntrenadorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador " + capturaRequestDto.getEntrenadorId()));

        Pokemon pokemon = pokemonRepository.findById(capturaRequestDto.getPokemonId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el pokemon " + capturaRequestDto.getPokemonId()));


        if (capturaRepository.countByEntrenadorId(entrenador.getId()) >= MAX_CAPTURAS) {
            throw new LimiteCapturasException("El entrenador " + entrenador.getNombre()
                    + " ya tiene " + MAX_CAPTURAS + " capturas");
        }

        Captura captura = new Captura();
        captura.setEntrenador(entrenador);
        captura.setPokemon(pokemon);
        captura.setMote(capturaRequestDto.getMote());
        captura.setFechaCaptura(LocalDateTime.now());

        return convertirADto(capturaRepository.save(captura));
    }

    public List<CapturaResponseDto> capturasEntrenador(Long id){

        List<CapturaResponseDto> resultado = new ArrayList<>();
        for (Captura captura : capturaRepository.findAllByEntrenadorId(id)) {
            resultado.add(convertirADto(captura));
        }
        return resultado;
    }


    public long totalCapturas(Long entrenadorId) {
        comprobarEntrenador(entrenadorId);
        return capturaRepository.countByEntrenadorId(entrenadorId);
    }

    private void comprobarEntrenador(Long entrenadorId) {
        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el entrenador " + entrenadorId);
        }
    }

    private CapturaResponseDto convertirADto(Captura captura) {
        return new CapturaResponseDto(
                captura.getId(),
                captura.getEntrenador().getNombre(),
                captura.getPokemon().getNombre(),
                captura.getFechaCaptura(),
                captura.getMote());
    }
}
