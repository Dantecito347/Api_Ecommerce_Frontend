package main.java.com.programacionIV.trabajos_api_2.service;

import com.programacionIV.trabajos_api_2.dto.PedidoRequestDTO;
import com.programacionIV.trabajos_api_2.entity.Cliente;
import com.programacionIV.trabajos_api_2.entity.Pedido;
import com.programacionIV.trabajos_api_2.repository.ClienteRepository;
import com.programacionIV.trabajos_api_2.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {
    @Test
    void testCrearPedido() {
        PedidoRepository pedidoRepo = Mockito.mock(PedidoRepository.class);
        ClienteRepository clienteRepo = Mockito.mock(ClienteRepository.class);
        PedidoService service = new PedidoService(pedidoRepo, clienteRepo);

        Cliente cliente = new Cliente("Juan","juan@test.com","Calle 123");
        cliente.setId(1L);

        Mockito.when(clienteRepo.findById(1L)).thenReturn(java.util.Optional.of(cliente));

        Pedido pedido = new Pedido(LocalDateTime.now(),"Pendiente",cliente);
        pedido.setId(1L);

        Mockito.when(pedidoRepo.save(Mockito.any())).thenReturn(pedido);

        PedidoRequestDTO dto = new PedidoRequestDTO(1L, LocalDateTime.now(), "Pendiente");
        var result = service.crearPedido(dto);

        assertEquals("Pendiente", result.getEstado());
        assertEquals("Juan", result.getClienteNombre());
    }
}
