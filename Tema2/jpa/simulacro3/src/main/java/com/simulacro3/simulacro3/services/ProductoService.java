package com.simulacro3.simulacro3.services;

import com.simulacro3.simulacro3.models.Producto;
import com.simulacro3.simulacro3.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> reposicion(){
       return productoRepository.findTop3ByOrderByPrecioAsc();
    }
}
