package com.simulacro1.simulacro1.service;

import com.simulacro1.simulacro1.dto.CitaDto;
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

@Service
public class CitasService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    public Cita agendar(CitaDto datos){
        Paciente paciente = pacienteRepository.findById(datos.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el paciente " + datos.getPacienteId()));
        Medico medico = medicoRepository.findById(datos.getMedicoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el medico " + datos.getPacienteId()));

        if (citaRepository.existsByMedicoIdAndFechaHora(medico.getId(), datos.getFechaHora())) {
            throw new CitaOcupadaException("El medico" + medico.getNombre() + "ya tiene una cita el" + datos.getFechaHora());
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFechaHora(datos.getFechaHora());
        cita.setMotivo(datos.getMotivo());

        return citaRepository.save(cita);
    }

    public void cancelarCita(Long id){
        if (!citaRepository.existsById(id)){
            throw new RecursoNoEncontradoException("No exsiste la cita con el id " + id);
        }
        citaRepository.deleteById(id);
    }

    public Cita actualizarMotivo(Long id, String motivo){
        Cita cita = new Cita();
        if (!citaRepository.existsById(id)){
            throw new RecursoNoEncontradoException("No exsiste la cita con el id " + id);
        }

        cita.setMotivo(motivo);

        return citaRepository.save(cita);
    }

    public List<Cita> verHistorial(Long id){
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado al paciente con el ID " + id));

        return citaRepository.findByPacienteIdOrderByFechaHoraAsc(id);
    }
}
