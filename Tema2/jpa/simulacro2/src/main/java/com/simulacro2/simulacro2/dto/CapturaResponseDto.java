package com.simulacro2.simulacro2.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CapturaResponseDto {

    private Long id;
    private String nombreEntrenador;
    private String nombrePokemon;
    private LocalDateTime fechaCaptura;
    private String mote;

}
