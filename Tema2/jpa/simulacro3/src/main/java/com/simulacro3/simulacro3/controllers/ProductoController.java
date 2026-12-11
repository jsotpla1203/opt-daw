package com.simulacro3.simulacro3.controllers;

import com.simulacro3.simulacro3.models.Producto;
import com.simulacro3.simulacro3.services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/reposicion")
    public ResponseEntity<List<Producto>> reponer(){
        return ResponseEntity.status(HttpStatus.OK).body(productoService.reposicion());
    }
}
