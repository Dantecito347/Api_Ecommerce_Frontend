package main.java.com.programacionIV.trabajos_api_2.service;

import com.programacionIV.trabajos_api_2.dto.ClienteRequestDTO;
import com.programacionIV.trabajos_api_2.repository.ClienteRepository;
import com.programacionIV.trabajos_api_2.entity.Cliente;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class ClienteServiceTest {
    @Test
    void testCrearCliente() {
        ClienteRepository repo = Mockito.mock(ClienteRepository.class);
        ClienteService service = new ClienteService(repo);

        ClienteRequestDTO dto = new ClienteRequestDTO("Juan", "juan@test.com", "Calle 123");
        Cliente cliente = new Cliente("Juan", "juan@test.com", "Calle 123");
        cliente.setId(1L);

        Mockito.when(repo.save(Mockito.any())).thenReturn(cliente);

        var result = service.crearCliente(dto);

        assertEquals("Juan", result.getNombre());
        assertEquals("juan@test.com", result.getEmail());
        assertEquals("Calle 123", result.getDireccion());
    }
}