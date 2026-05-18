package main.java.com.programacionIV.trabajos_api_2.service;
import com.programacionIV.trabajos_api_2.dto.ProductoRequestDTO;
import com.programacionIV.trabajos_api_2.dto.ProductoResponseDTO;
import com.programacionIV.trabajos_api_2.entity.Producto;
import com.programacionIV.trabajos_api_2.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public ProductoResponseDTO crearProducto(ProductoRequestDTO dto) {
        Producto producto = new Producto(dto.getNombre(), dto.getPrecio(), dto.getStock());
        Producto guardado = productoRepository.save(producto);
        return new ProductoResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getPrecio(), guardado.getStock());
    }

    public List<ProductoResponseDTO> listarProductos() {
        return productoRepository.findAll().stream()
                .map(p -> new ProductoResponseDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getStock()))
                .collect(Collectors.toList());
    }
}
