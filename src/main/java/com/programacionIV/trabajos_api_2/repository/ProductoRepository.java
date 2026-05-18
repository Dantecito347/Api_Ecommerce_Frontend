package main.java.com.programacionIV.trabajos_api_2.repository;
import com.programacionIV.trabajos_api_2.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByStockGreaterThan(Integer stock);
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
