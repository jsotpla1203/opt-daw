package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.dto.CitaRequestDto;
import com.simulacro1.simulacro1.dto.MotivoRequestDto;
import com.simulacro1.simulacro1.exception.CitaOcupadaException;
import com.simulacro1.simulacro1.exception.RecursoNoEncontradoException;
import com.simulacro1.simulacro1.model.Cita;
import com.simulacro1.simulacro1.model.Medico;
import com.simulacro1.simulacro1.model.Paciente;
import com.simulacro1.simulacro1.repository.CitaRepository;
import com.simulacro1.simulacro1.repository.MedicoRepository;
import com.simulacro1.simulacro1.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class CitaService {

    @Autowired
    CitaRepository citaRepository;

    @Autowired
    MedicoRepository medicoRepository;

    @Autowired
    PacienteRepository pacienteRepository;

    public Cita agendar(CitaRequestDto datos){
        Paciente paciente = pacienteRepository.findById(datos.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el paciente " + datos.getPacienteId()));

        Medico medico = medicoRepository.findById(datos.getMedicoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el medico "  + datos.getMedicoId()));

        if (citaRepository.existsByMedicoIdAndFechaHora(datos.getMedicoId(), datos.getFechaHora())){
            throw new CitaOcupadaException("La cita de" + medico.getNombre() +  " esta ocupada");
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFechaHora(datos.getFechaHora());
        cita.setMotivo(datos.getMotivo());

        return citaRepository.save(cita);
    }

    public void cancelar(Long id){
        if (!citaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la cita " + id);
        }
        citaRepository.deleteById(id);
    }

    public Cita motivo(Long id, String motivo){
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cita " + id));

        cita.setMotivo(motivo);
        return citaRepository.save(cita);
    }

    public List<Cita> historial(Long id){
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe"));

        return citaRepository.findByPacienteIdOrderByFechaHoraAsc(id);
    }



}
