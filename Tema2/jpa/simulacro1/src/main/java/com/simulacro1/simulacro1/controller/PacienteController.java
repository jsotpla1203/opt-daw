package com.simulacro1.simulacro1.controller;

import com.simulacro1.simulacro1.model.Paciente;
import com.simulacro1.simulacro1.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<Paciente> crear(@Valid @RequestBody Paciente paciente){
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.crear(paciente));
    }

    @GetMapping
    public ResponseEntity<List<Paciente>> mostrarTodos(){
        return ResponseEntity.status(HttpStatus.OK).body(pacienteService.mostrarTodos());
    }


}
