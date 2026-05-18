package main.java.com.programacionIV.trabajos_api_2.dto;  
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class ProductoRequestDTO {
    @NotBlank
    private String nombre;
    @NotNull
    private Double precio;
    @NotNull
    private Integer stock;

    public ProductoRequestDTO() {}

    public ProductoRequestDTO(String nombre, Double precio, Integer stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
