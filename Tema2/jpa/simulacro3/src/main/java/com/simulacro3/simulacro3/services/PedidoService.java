package com.simulacro3.simulacro3.services;

import com.simulacro3.simulacro3.dtos.PedidoRequestDto;
import com.simulacro3.simulacro3.dtos.PedidoResponseDto;
import com.simulacro3.simulacro3.enums.EstadoPedido;
import com.simulacro3.simulacro3.exception.ExcesoStockException;
import com.simulacro3.simulacro3.exception.PedidoYaRecibidoException;
import com.simulacro3.simulacro3.exception.RecursoNoEncontradoException;
import com.simulacro3.simulacro3.models.Pedido;
import com.simulacro3.simulacro3.models.Producto;
import com.simulacro3.simulacro3.repositories.PedidoRepository;
import com.simulacro3.simulacro3.repositories.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    private static final int STOCK_MAX = 10000;
    private static final BigDecimal RECARGO_REFRIGERACION = new BigDecimal("1.15");


    public PedidoResponseDto registrarPedido(PedidoRequestDto datos){
        Producto producto = productoRepository.findById(datos.getProductoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No hay productos con el id " + datos.getProductoId()));

        if (producto.getStock() + datos.getCantidad() >= STOCK_MAX){
            throw new ExcesoStockException("Se ha alcanzado el maximo de stock");
        }

        BigDecimal coste = producto.getPrecio().multiply(BigDecimal.valueOf(datos.getCantidad()));

        if (producto.getCategoria().getRequiereRefrigeracion()) {
            coste = coste.multiply(RECARGO_REFRIGERACION);
        }

        coste = coste.setScale(2, RoundingMode.HALF_UP);

        Pedido pedido = new Pedido();
        pedido.setCoste(coste);
        pedido.setEstado(EstadoPedido.SOLICITADO);
        pedido.setFecha(LocalDate.now());
        pedido.setCantidad(datos.getCantidad());
        pedido.setProducto(producto);

        return pasarDto(pedidoRepository.save(pedido));
    }

    @Transactional
    public PedidoResponseDto recibir(Long id){
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No hay pedidos con el id " + id));

        if (pedido.getEstado().equals(EstadoPedido.RECIBIDO)){
            throw new PedidoYaRecibidoException("El pedido ya ha sido recibido");
        }

        Producto producto = pedido.getProducto();

        pedido.setEstado(EstadoPedido.RECIBIDO);
        producto.setStock(producto.getStock() + pedido.getCantidad());
        productoRepository.save(producto);


        return pasarDto(pedidoRepository.save(pedido));
    }

    public List<PedidoResponseDto> estado(EstadoPedido estado){
        List<PedidoResponseDto> pedidos = new ArrayList<>();

        for (Pedido pedido : pedidoRepository.findByEstado(estado)){
            pedidos.add(pasarDto(pedido));
        }

        return pedidos;
    }

    public PedidoResponseDto pasarDto(Pedido pedido){
        return new PedidoResponseDto(
                pedido.getId(),
                pedido.getProducto().getNombre(),
                pedido.getCantidad(),
                pedido.getCoste(),
                pedido.getEstado(),
                pedido.getFecha()
        );
    }
}
