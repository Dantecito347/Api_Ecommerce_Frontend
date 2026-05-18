package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.ClienteRequestDTO;
import com.programacionIV.trabajos_api_2.dto.ClienteResponseDTO;
import com.programacionIV.trabajos_api_2.service.ClienteService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

class ClienteControllerTest {
    @Test
    void testCrearCliente() {
        ClienteService service = mock(ClienteService.class);
        ClienteController controller = new ClienteController(service);

        ClienteRequestDTO dto = new ClienteRequestDTO("Juan","juan@test.com","Calle 123");
        ClienteResponseDTO response = new ClienteResponseDTO(1L,"Juan","juan@test.com","Calle 123");

        when(service.crearCliente(dto)).thenReturn(response);

        var result = controller.crearCliente(dto);

        assertEquals("Juan", result.getNombre());
        assertEquals("juan@test.com", result.getEmail());
        assertEquals("Calle 123", result.getDireccion());
    }

    @Test
    void testListarClientes() {
        ClienteService service = mock(ClienteService.class);
        ClienteController controller = new ClienteController(service);

        var response = List.of(new ClienteResponseDTO(1L,"Ana","ana@test.com","Av. Siempre Viva"));
        when(service.listarClientes()).thenReturn(response);

        var result = controller.listarClientes();

        assertEquals(1, result.size());
        assertEquals("Ana", result.get(0).getNombre());
        assertEquals("Av. Siempre Viva", result.get(0).getDireccion());
    }
}
