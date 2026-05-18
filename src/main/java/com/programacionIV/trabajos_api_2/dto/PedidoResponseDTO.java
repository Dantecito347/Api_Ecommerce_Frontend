package main.java.com.programacionIV.trabajos_api_2.dto;
import java.time.LocalDateTime;
import java.util.List;
public class PedidoResponseDTO {
    private Long id;
    private LocalDateTime fecha;
    private String estado;
    private String clienteNombre;
    private List<DetallePedidoResponseDTO> detalles;

    public PedidoResponseDTO(Long id, LocalDateTime fecha, String estado, String clienteNombre, List<DetallePedidoResponseDTO> detalles) {
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
        this.clienteNombre = clienteNombre;
        this.detalles = detalles;
    }

    public Long getId() { return id; }
    public LocalDateTime getFecha() { return fecha; }   
    public String getEstado() { return estado; }
    public String getClienteNombre() { return clienteNombre; }
    public List<DetallePedidoResponseDTO> getDetalles() { return detalles; }
}
