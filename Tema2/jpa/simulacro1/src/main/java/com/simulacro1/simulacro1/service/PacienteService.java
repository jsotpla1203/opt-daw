package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.model.Paciente;
import com.simulacro1.simulacro1.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public Paciente crear(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> mostrarTodos(){
        return pacienteRepository.findAll();
    }
}
