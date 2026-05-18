package main.java.com.programacionIV.trabajos_api_2.controller;

import com.programacionIV.trabajos_api_2.dto.ProductoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.ProductoResponseDTO;
import com.programacionIV.trabajos_api_2.service.ProductoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoControllerTest {
    @Test
    void testCrearProducto() {
        ProductoService service = mock(ProductoService.class);
        ProductoController controller = new ProductoController(service);

        ProductoRequestDTO dto = new ProductoRequestDTO("Laptop",1500.0,10);
        ProductoResponseDTO response = new ProductoResponseDTO(1L,"Laptop",1500.0,10);

        when(service.crearProducto(dto)).thenReturn(response);

        var result = controller.crearProducto(dto);

        assertEquals("Laptop", result.getNombre());
        assertEquals(10, result.getStock());
    }
}
