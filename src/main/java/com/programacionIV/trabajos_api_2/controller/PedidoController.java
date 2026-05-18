package com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.PedidoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.PedidoResponseDTO;
import com.programacionIV.trabajos_api_2.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public PedidoResponseDTO crearPedido(@RequestBody PedidoRequestDTO dto) {
        return pedidoService.crearPedido(dto);
    }

    @GetMapping("/cliente/{id}")
    public List<PedidoResponseDTO> listarPedidosPorCliente(@PathVariable Long id) {
        return pedidoService.listarPedidosPorCliente(id);
    }

    @DeleteMapping("/{id}")
    public String cancelarPedido(@PathVariable Long id) {
        return "Pedido cancelado";
    }
}