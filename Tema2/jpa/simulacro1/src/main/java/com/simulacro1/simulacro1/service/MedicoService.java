package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.model.Medico;
import com.simulacro1.simulacro1.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public Medico registrar(Medico medico){
        return medicoRepository.save(medico);
    }

    public List<Medico> buscarEspecialidad(String especialidad){

        List<Medico> medicos = new ArrayList<>();

        for (Medico medico : medicoRepository.findByEspecialidadIgnoreCase(especialidad)){
            medicos.add(medico);
        }

        return medicos;
    }
}
