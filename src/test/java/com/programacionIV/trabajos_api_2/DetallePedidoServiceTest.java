package main.java.com.programacionIV.trabajos_api_2.service;

import com.programacionIV.trabajos_api_2.dto.DetallePedidoRequestDTO;
import com.programacionIV.trabajos_api_2.entity.DetallePedido;
import com.programacionIV.trabajos_api_2.entity.Pedido;
import com.programacionIV.trabajos_api_2.entity.Producto;
import com.programacionIV.trabajos_api_2.repository.DetallePedidoRepository;
import com.programacionIV.trabajos_api_2.repository.PedidoRepository;
import com.programacionIV.trabajos_api_2.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class DetallePedidoServiceTest {
    @Test
    void testAgregarDetalle() {
        DetallePedidoRepository detalleRepo = Mockito.mock(DetallePedidoRepository.class);
        PedidoRepository pedidoRepo = Mockito.mock(PedidoRepository.class);
        ProductoRepository productoRepo = Mockito.mock(ProductoRepository.class);

        DetallePedidoService service = new DetallePedidoService(detalleRepo, pedidoRepo, productoRepo);

        Pedido pedido = new Pedido(LocalDateTime.now(),"Pendiente",null);
        pedido.setId(1L);

        Producto producto = new Producto("Laptop",1500.0,10);
        producto.setId(1L);

        Mockito.when(pedidoRepo.findById(1L)).thenReturn(java.util.Optional.of(pedido));
        Mockito.when(productoRepo.findById(1L)).thenReturn(java.util.Optional.of(producto));

        DetallePedido detalle = new DetallePedido(2,3000.0,pedido,producto);
        detalle.setId(1L);

        Mockito.when(detalleRepo.save(Mockito.any())).thenReturn(detalle);

        DetallePedidoRequestDTO dto = new DetallePedidoRequestDTO(1L,1L,2);
        var result = service.agregarDetalle(dto);

        assertEquals("Laptop", result.getProductoNombre());
        assertEquals(2, result.getCantidad());
        assertEquals(3000.0, result.getSubtotal());
    }
}
