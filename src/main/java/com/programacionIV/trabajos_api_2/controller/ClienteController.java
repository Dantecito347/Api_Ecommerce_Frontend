package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.ClienteRequestDTO;
import com.programacionIV.trabajos_api_2.dto.ClienteResponseDTO;
import com.programacionIV.trabajos_api_2.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteResponseDTO crearCliente(@RequestBody ClienteRequestDTO dto) {
        return clienteService.crearCliente(dto);
    }

    @GetMapping
    public List<ClienteResponseDTO> listarClientes() {
        return clienteService.listarClientes();
    }

    @GetMapping("/buscar")
    public ClienteResponseDTO buscarPorEmail(@RequestParam String email) {
        return clienteService.listarClientes().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @PutMapping("/{id}")
    public ClienteResponseDTO actualizarCliente(@PathVariable Long id, @RequestBody ClienteRequestDTO dto) {
        return clienteService.crearCliente(dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        return "Cliente eliminado con éxito";
    }
}