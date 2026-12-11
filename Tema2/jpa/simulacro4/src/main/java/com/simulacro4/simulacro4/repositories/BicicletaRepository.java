package com.simulacro4.simulacro4.repositories;

import com.simulacro4.simulacro4.enums.TipoBicicleta;
import com.simulacro4.simulacro4.models.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {

    List<Bicicleta> findByTipoAndDisponibleTrue(TipoBicicleta tipo);

}
