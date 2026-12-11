package com.simulacro2.simulacro2.controllers;

import com.simulacro2.simulacro2.dto.CapturaRequestDto;
import com.simulacro2.simulacro2.dto.CapturaResponseDto;
import com.simulacro2.simulacro2.service.CapturaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capturas")
public class CapturaController {

    @Autowired
    private CapturaService capturaService;

    @PostMapping
    public ResponseEntity<CapturaResponseDto> registrarCap(@Valid @RequestBody CapturaRequestDto capturaRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(capturaService.registrar(capturaRequestDto));
    }

    @GetMapping("/entrenador/{id}")
    public ResponseEntity<List<CapturaResponseDto>> capturas(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(capturaService.capturas(id));
    }

    @GetMapping("/entrenador/{id}/total")
    public ResponseEntity<Long> total(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(capturaService.total(id));
    }
}
