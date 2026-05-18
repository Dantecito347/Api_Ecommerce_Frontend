package main.java.com.programacionIV.trabajos_api_2.repository;
import com.programacionIV.trabajos_api_2.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteId(Long clienteId);
    @Query("SELECT p FROM Pedido p WHERE p.estado = 'Confirmado'")
    List<Pedido> findPedidosConfirmados();
}
