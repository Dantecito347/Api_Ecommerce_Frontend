package main.java.com.programacionIV.trabajos_api_2.service;
import com.programacionIV.trabajos_api_2.dto.ClienteRequestDTO;
import com.programacionIV.trabajos_api_2.dto.ClienteResponseDTO;
import com.programacionIV.trabajos_api_2.entity.Cliente;
import com.programacionIV.trabajos_api_2.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponseDTO crearCliente(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente(dto.getNombre(), dto.getEmail(), dto.getDireccion());
        Cliente guardado = clienteRepository.save(cliente);
        return new ClienteResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getEmail(), guardado.getDireccion());
    }

    public List<ClienteResponseDTO> listarClientes() {
        return clienteRepository.findAll().stream()
                .map(c -> new ClienteResponseDTO(c.getId(), c.getNombre(), c.getEmail(), c.getDireccion()))
                .collect(Collectors.toList());
    }
}
