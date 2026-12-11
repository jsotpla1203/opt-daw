package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.model.Paciente;
import com.simulacro1.simulacro1.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public Paciente registrar(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> verPacientes(){
        List<Paciente> pacientes = new ArrayList<>();

        for (Paciente paciente : pacienteRepository.findAll()){
            pacientes.add(paciente);
        }
        return pacientes;
    }
}
