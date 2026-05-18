package main.java.com.programacionIV.trabajos_api_2.service;
import com.programacionIV.trabajos_api_2.dto.PedidoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.PedidoResponseDTO;
import com.programacionIV.trabajos_api_2.dto.DetallePedidoResponseDTO;
import com.programacionIV.trabajos_api_2.entity.Cliente;
import com.programacionIV.trabajos_api_2.entity.Pedido;
import com.programacionIV.trabajos_api_2.repository.ClienteRepository;
import com.programacionIV.trabajos_api_2.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public PedidoResponseDTO crearPedido(PedidoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Pedido pedido = new Pedido(dto.getFecha(), dto.getEstado(), cliente);
        Pedido guardado = pedidoRepository.save(pedido);

        return new PedidoResponseDTO(
                guardado.getId(),
                guardado.getFecha(),
                guardado.getEstado(),
                guardado.getCliente().getNombre(),
                guardado.getDetalles() != null
                        ? guardado.getDetalles().stream()
                            .map(d -> new DetallePedidoResponseDTO(d.getId(), d.getProducto().getNombre(), d.getCantidad(), d.getSubtotal()))
                            .collect(Collectors.toList())
                        : List.of()
        );
    }

    public List<PedidoResponseDTO> listarPedidosPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId).stream()
                .map(p -> new PedidoResponseDTO(
                        p.getId(),
                        p.getFecha(),
                        p.getEstado(),
                        p.getCliente().getNombre(),
                        p.getDetalles().stream()
                                .map(d -> new DetallePedidoResponseDTO(d.getId(), d.getProducto().getNombre(), d.getCantidad(), d.getSubtotal()))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }
}
