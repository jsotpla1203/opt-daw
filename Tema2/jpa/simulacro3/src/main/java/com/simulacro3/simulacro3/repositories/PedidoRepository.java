package com.simulacro3.simulacro3.repositories;

import com.simulacro3.simulacro3.enums.EstadoPedido;
import com.simulacro3.simulacro3.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByEstado(EstadoPedido estado);
}
