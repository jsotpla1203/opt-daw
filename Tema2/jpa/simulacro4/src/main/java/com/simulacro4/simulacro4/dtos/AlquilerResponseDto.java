package com.simulacro4.simulacro4.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class AlquilerResponseDto {

    private Long id;
    private String nombreUsuario;
    private String modeloBicicleta;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
}