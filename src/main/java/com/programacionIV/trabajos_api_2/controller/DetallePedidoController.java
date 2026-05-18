package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.DetallePedidoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.DetallePedidoResponseDTO;
import com.programacionIV.trabajos_api_2.service.DetallePedidoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/detalles")
public class DetallePedidoController {
    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    @PostMapping
    public DetallePedidoResponseDTO agregarDetalle(@RequestBody DetallePedidoRequestDTO dto) {
        return detallePedidoService.agregarDetalle(dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarDetalle(@PathVariable Long id) {
        return "Detalle eliminado";
    }
}