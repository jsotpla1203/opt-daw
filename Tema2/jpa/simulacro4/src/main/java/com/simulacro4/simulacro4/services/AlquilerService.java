package com.simulacro4.simulacro4.services;

import com.simulacro4.simulacro4.dtos.AlquilerRequestDto;
import com.simulacro4.simulacro4.dtos.AlquilerResponseDto;
import com.simulacro4.simulacro4.exceptions.AlquilerYaDevueltoException;
import com.simulacro4.simulacro4.exceptions.BicicletaNoDisponibleException;
import com.simulacro4.simulacro4.exceptions.RecursoNoEncontradoException;
import com.simulacro4.simulacro4.models.Alquiler;
import com.simulacro4.simulacro4.models.Bicicleta;
import com.simulacro4.simulacro4.models.Usuario;
import com.simulacro4.simulacro4.repositories.AlquilerRepository;
import com.simulacro4.simulacro4.repositories.BicicletaRepository;
import com.simulacro4.simulacro4.repositories.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlquilerService {

    @Autowired
    AlquilerRepository alquilerRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    BicicletaRepository bicicletaRepository;

    @Transactional
    public AlquilerResponseDto alquilar(AlquilerRequestDto datos){

        Usuario usuario = usuarioRepository.findById(datos.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado el usuario con el id " + datos.getUsuarioId()));

        Bicicleta bicicleta = bicicletaRepository.findById(datos.getBicicletaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado la bicicleta con el id " + datos.getBicicletaId()));

        if (bicicleta.getDisponible() == false){
            throw new BicicletaNoDisponibleException("La bicicleta no esta disponible");
        }

        bicicleta.setDisponible(false);
        bicicletaRepository.save(bicicleta);

        Alquiler alquiler = new Alquiler();

        alquiler.setFechaInicio(LocalDateTime.now());
        alquiler.setUsuario(usuario);
        alquiler.setBicicleta(bicicleta);

        return pasarADto(alquilerRepository.save(alquiler));
    }

    public AlquilerResponseDto devolver(Long id){

        Alquiler alquiler = alquilerRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado el alquiler " + id));

        if (alquiler.getFechaFin() != null){
            throw new AlquilerYaDevueltoException("El alquiler " + id + " ya se devolvió");
        }

        Bicicleta bicicleta = alquiler.getBicicleta();
        bicicleta.setDisponible(true);

        bicicletaRepository.save(bicicleta);

        alquiler.setFechaFin(LocalDateTime.now());

        return pasarADto(alquilerRepository.save(alquiler));
    }

    public List<AlquilerResponseDto> alquileresUsuario(Long id){

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se ha encontrado el usuario con el id " + id));

        List<AlquilerResponseDto> resultado = new ArrayList<>();

        for (Alquiler alquiler : alquilerRepository.findByUsuarioIdOrderByFechaInicioDesc(id)){
            resultado.add(pasarADto(alquiler));
        }

        return resultado;
    }


    public AlquilerResponseDto pasarADto(Alquiler alquiler){
        return new AlquilerResponseDto(
                alquiler.getId(),
                alquiler.getUsuario().getNombre(),
                alquiler.getBicicleta().getModelo(),
                alquiler.getFechaInicio(),
                alquiler.getFechaFin()
        );
    }
}
