package com.simulacro1.simulacro1.controller;

import com.simulacro1.simulacro1.model.Medico;
import com.simulacro1.simulacro1.service.MedicosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicosService medicosService;

    @PostMapping
    public ResponseEntity<Medico> crear(@Valid @RequestBody Medico medico){
        return ResponseEntity.status(HttpStatus.CREATED).body(medicosService.crear(medico));
    }

    @GetMapping("/especialidad/{tipo}")
    public ResponseEntity<List<Medico>> buscarEspecialidad(@PathVariable String tipo){
        return ResponseEntity.ok(medicosService.buscarPorEspecialidad(tipo));
    }

}
