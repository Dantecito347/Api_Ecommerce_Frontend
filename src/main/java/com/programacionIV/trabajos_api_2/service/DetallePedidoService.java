package main.java.com.programacionIV.trabajos_api_2.service;
import com.programacionIV.trabajos_api_2.dto.DetallePedidoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.DetallePedidoResponseDTO;
import com.programacionIV.trabajos_api_2.entity.DetallePedido;
import com.programacionIV.trabajos_api_2.entity.Pedido;
import com.programacionIV.trabajos_api_2.entity.Producto;
import com.programacionIV.trabajos_api_2.repository.DetallePedidoRepository;
import com.programacionIV.trabajos_api_2.repository.PedidoRepository;
import com.programacionIV.trabajos_api_2.repository.ProductoRepository;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class DetallePedidoService {
    private final DetallePedidoRepository detallePedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository, PedidoRepository pedidoRepository, ProductoRepository productoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    public DetallePedidoResponseDTO agregarDetalle(DetallePedidoRequestDTO dto) {
        Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < dto.getCantidad()) {
            throw new RuntimeException("Stock insuficiente");
        }

        Double subtotal = producto.getPrecio() * dto.getCantidad();
        DetallePedido detalle = new DetallePedido(dto.getCantidad(), subtotal, pedido, producto);

        producto.setStock(producto.getStock() - dto.getCantidad()); // actualizar stock
        productoRepository.save(producto);

        DetallePedido guardado = detallePedidoRepository.save(detalle);

        return new DetallePedidoResponseDTO(guardado.getId(), producto.getNombre(), guardado.getCantidad(), guardado.getSubtotal());
    }

    public List<DetallePedidoResponseDTO> listarDetallesPorPedido(Long pedidoId) {
    return detallePedidoRepository.findByPedidoId(pedidoId)
            .stream()
            .map(d -> new DetallePedidoResponseDTO(
                    d.getId(),
                    d.getProducto().getNombre(),
                    d.getCantidad(),
                    d.getSubtotal()
            ))
            .collect(Collectors.toList());
}

}
