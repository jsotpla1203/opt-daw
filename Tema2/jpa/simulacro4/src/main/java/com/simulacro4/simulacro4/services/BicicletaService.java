package com.simulacro4.simulacro4.services;

import com.simulacro4.simulacro4.enums.TipoBicicleta;
import com.simulacro4.simulacro4.models.Bicicleta;
import com.simulacro4.simulacro4.repositories.BicicletaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BicicletaService {

    @Autowired
    BicicletaRepository bicicletaRepository;

    public Bicicleta registrar(Bicicleta bicicleta){
        bicicleta.setDisponible(true);
        return bicicletaRepository.save(bicicleta);
    }

    public List<Bicicleta> disponibles(TipoBicicleta tipo){
        return bicicletaRepository.findByTipoAndDisponibleTrue(tipo);
    }
}
