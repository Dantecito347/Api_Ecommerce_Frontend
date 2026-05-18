package main.java.com.programacionIV.trabajos_api_2.dto;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
public class PedidoRequestDTO {
    @NotNull
    private Long clienteId;
    @NotNull
    private LocalDateTime fecha;
    private String estado;

    public PedidoRequestDTO() {}

    public PedidoRequestDTO(Long clienteId, LocalDateTime fecha, String estado) {
        this.clienteId = clienteId;
        this.fecha = fecha;
        this.estado = estado;
    }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
