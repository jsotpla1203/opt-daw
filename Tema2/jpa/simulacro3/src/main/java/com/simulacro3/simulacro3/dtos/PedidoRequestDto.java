package com.simulacro3.simulacro3.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoRequestDto {

    @NotNull(message = "el producto es obligatorio")
    private Long productoId;

    @Positive(message = "La cantidad tiene que ser positiva")
    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;
}
