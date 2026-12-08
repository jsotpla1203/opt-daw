package com.simulacro2.simulacro2.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CapturaRequestDto {

    @NotNull(message = "El id del entrenador no puede ser nulo")
    private Long entrenadorId;

    @NotNull(message = "El Pokémon es obligatorio")
    private Long pokemonId;

    private String mote;
}
