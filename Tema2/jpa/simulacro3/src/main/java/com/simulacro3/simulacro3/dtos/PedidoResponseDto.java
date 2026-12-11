package com.simulacro3.simulacro3.dtos;

import com.simulacro3.simulacro3.enums.EstadoPedido;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class PedidoResponseDto {

    private Long id;
    private String nombreProducto;
    private Integer cantidad;
    private BigDecimal coste;
    private EstadoPedido estado;
    private LocalDate fecha;

}
