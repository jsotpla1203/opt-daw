package com.simulacro3.simulacro3.repositories;

import com.simulacro3.simulacro3.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findTop3ByOrderByPrecioAsc();
}
