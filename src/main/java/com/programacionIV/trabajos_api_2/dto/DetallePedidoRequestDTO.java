package main.java.com.programacionIV.trabajos_api_2.dto;
import jakarta.validation.constraints.NotNull;
public class DetallePedidoRequestDTO {
    @NotNull
    private Long pedidoId;
    @NotNull
    private Long productoId;
    @NotNull
    private Integer cantidad;

    public DetallePedidoRequestDTO() {}

    public DetallePedidoRequestDTO(Long pedidoId, Long productoId, Integer cantidad) {
        this.pedidoId = pedidoId;
        this.productoId = productoId;
        this.cantidad = cantidad;
    }

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
