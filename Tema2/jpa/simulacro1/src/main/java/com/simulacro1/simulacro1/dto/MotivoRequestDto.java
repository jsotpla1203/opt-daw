package com.simulacro1.simulacro1.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MotivoRequestDto {

    @NotBlank(message = "El motivo es obligatorio")
    private String motivo;
}