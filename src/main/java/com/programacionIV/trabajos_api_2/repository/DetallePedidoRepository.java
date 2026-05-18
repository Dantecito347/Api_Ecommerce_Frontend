package main.java.com.programacionIV.trabajos_api_2.repository;
import com.programacionIV.trabajos_api_2.entity.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
    List<DetallePedido> findByPedidoId(Long pedidoId);
    List<DetallePedido> findByProductoId(Long productoId);
}
