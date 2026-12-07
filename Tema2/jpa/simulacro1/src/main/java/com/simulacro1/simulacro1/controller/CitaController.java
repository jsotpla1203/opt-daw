package com.simulacro1.simulacro1.controller;

import com.simulacro1.simulacro1.dto.CitaDto;
import com.simulacro1.simulacro1.dto.MotivoDto;
import com.simulacro1.simulacro1.model.Cita;
import com.simulacro1.simulacro1.service.CitasService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {
    @Autowired
    private CitasService citasService;

    @PostMapping
    public ResponseEntity<Cita> agendar(@Valid @RequestBody CitaDto datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(citasService.agendar(datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        citasService.cancelarCita(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/motivo")
    public ResponseEntity<Cita> actualizarMotivo(@PathVariable Long id,
                                                 @Valid @RequestBody MotivoDto datos) {
        return ResponseEntity.ok(citasService.actualizarMotivo(id, datos.getMotivo()));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> dePaciente(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(citasService.verHistorial(pacienteId));
    }
}
