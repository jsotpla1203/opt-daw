package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.model.Medico;
import com.simulacro1.simulacro1.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicosService {

    @Autowired
    private MedicoRepository medicoRepository;

    public Medico crear(Medico medico){
        return medicoRepository.save(medico);
    }

    public List<Medico> buscarPorEspecialidad(String especialidad){
        return medicoRepository.findByEspecialidadIgnoreCase(especialidad);
    }


}
