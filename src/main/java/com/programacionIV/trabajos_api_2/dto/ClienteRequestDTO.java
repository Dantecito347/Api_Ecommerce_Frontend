package main.java.com.programacionIV.trabajos_api_2.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
public class ClienteRequestDTO {
      @NotBlank
    private String nombre;
    @Email
    private String email;
    private String direccion;

    public ClienteRequestDTO() {}

    public ClienteRequestDTO(String nombre, String email, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
