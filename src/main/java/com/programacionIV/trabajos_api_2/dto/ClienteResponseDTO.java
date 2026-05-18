package main.java.com.programacionIV.trabajos_api_2.dto;

public class ClienteResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String direccion;
    
    public ClienteResponseDTO(Long id, String nombre, String email, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
}
