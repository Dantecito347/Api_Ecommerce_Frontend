package main.java.com.programacionIV.trabajos_api_2.repository;

import com.programacionIV.trabajos_api_2.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Cliente findByEmail(String email);
    Cliente findByApellidoIgnoreCase(String apellido);
}
