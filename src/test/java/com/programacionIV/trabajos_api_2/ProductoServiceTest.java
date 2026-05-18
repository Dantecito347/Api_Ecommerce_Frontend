package main.java.com.programacionIV.trabajos_api_2.service;

import com.programacionIV.trabajos_api_2.dto.ProductoRequestDTO;
import com.programacionIV.trabajos_api_2.repository.ProductoRepository;
import com.programacionIV.trabajos_api_2.entity.Producto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoServiceTest {
    @Test
    void testCrearProducto() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        ProductoRequestDTO dto = new ProductoRequestDTO("Laptop", 1500.0, 10);
        Producto producto = new Producto("Laptop", 1500.0, 10);
        producto.setId(1L);

        Mockito.when(repo.save(Mockito.any())).thenReturn(producto);

        var result = service.crearProducto(dto);

        assertEquals("Laptop", result.getNombre());
        assertEquals(1500.0, result.getPrecio());
        assertEquals(10, result.getStock());
    }
}
