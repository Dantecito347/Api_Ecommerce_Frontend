package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.DetallePedidoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.DetallePedidoResponseDTO;
import com.programacionIV.trabajos_api_2.service.DetallePedidoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DetallePedidoControllerTest {
    @Test
    void testAgregarDetalle() {
        DetallePedidoService service = mock(DetallePedidoService.class);
        DetallePedidoController controller = new DetallePedidoController(service);

        DetallePedidoRequestDTO dto = new DetallePedidoRequestDTO(1L,1L,2);
        DetallePedidoResponseDTO response = new DetallePedidoResponseDTO(1L,"Laptop",2,3000.0);

        when(service.agregarDetalle(dto)).thenReturn(response);

        var result = controller.agregarDetalle(dto);

        assertEquals("Laptop", result.getProductoNombre());
        assertEquals(2, result.getCantidad());
        assertEquals(3000.0, result.getSubtotal());
    }
}
