package com.simulacro3.simulacro3.controllers;

import com.simulacro3.simulacro3.dtos.PedidoRequestDto;
import com.simulacro3.simulacro3.dtos.PedidoResponseDto;
import com.simulacro3.simulacro3.enums.EstadoPedido;
import com.simulacro3.simulacro3.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping()
    public ResponseEntity<PedidoResponseDto> registrar(@Valid @RequestBody PedidoRequestDto pedidoRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.registrarPedido(pedidoRequestDto));
    }

    @PutMapping("/{id}/recepcion")
    public ResponseEntity<PedidoResponseDto> recibir(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.recibir(id));
    }

    @GetMapping()
    public ResponseEntity<List<PedidoResponseDto>> estado(@RequestParam EstadoPedido estado){
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.estado(estado));
    }
}
