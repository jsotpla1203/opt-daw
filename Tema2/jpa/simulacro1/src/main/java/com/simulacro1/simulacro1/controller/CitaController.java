package com.simulacro1.simulacro1.controller;

import com.simulacro1.simulacro1.dto.CitaRequestDto;
import com.simulacro1.simulacro1.dto.MotivoRequestDto;
import com.simulacro1.simulacro1.model.Cita;
import com.simulacro1.simulacro1.model.Paciente;
import com.simulacro1.simulacro1.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @PostMapping
    public ResponseEntity<Cita> nueva(@Valid @RequestBody CitaRequestDto citaRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.agendar(citaRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity cancelar(@PathVariable Long id){
        citaService.cancelar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/motivo")
    public ResponseEntity<Cita> motivo(@PathVariable Long id,
                                       @Valid @RequestBody MotivoRequestDto motivo){
        return ResponseEntity.status(HttpStatus.OK).body(citaService.motivo(id, motivo.getMotivo()));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> historial(@PathVariable Long pacienteId){
        return ResponseEntity.ok(citaService.historial(pacienteId));
    }

}
