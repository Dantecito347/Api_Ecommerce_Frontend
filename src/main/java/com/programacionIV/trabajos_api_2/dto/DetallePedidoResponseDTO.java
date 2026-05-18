package main.java.com.programacionIV.trabajos_api_2.dto;

public class DetallePedidoResponseDTO {
    private Long id;
    private String productoNombre;
    private Integer cantidad;
    private Double subtotal;

    public DetallePedidoResponseDTO(Long id, String productoNombre, Integer cantidad, Double subtotal) {
        this.id = id;
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }
    
    public Long getId() { return id; }
    public String getProductoNombre() { return productoNombre; }
    public Integer getCantidad() { return cantidad; }
    public Double getSubtotal() { return subtotal; }
}
