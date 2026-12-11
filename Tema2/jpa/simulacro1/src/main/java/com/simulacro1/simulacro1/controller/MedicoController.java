package com.simulacro1.simulacro1.controller;

import com.simulacro1.simulacro1.model.Medico;
import com.simulacro1.simulacro1.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @PostMapping
    public ResponseEntity<Medico> registrar(@Valid @RequestBody Medico medico){
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.registrar(medico));
    }

    @GetMapping("/especialidad/{tipo}")
    public ResponseEntity<List<Medico>> buscar(@PathVariable String tipo){
        return ResponseEntity.status(HttpStatus.OK).body(medicoService.buscarEspecialidad(tipo));
    }




}
