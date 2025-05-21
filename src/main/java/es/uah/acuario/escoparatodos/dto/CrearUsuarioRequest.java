package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CrearUsuarioRequest", description = "Datos necesarios para registrar un nuevo usuario")
public class CrearUsuarioRequest {

    @Schema(description = "Nombre del usuario", example = "Juan Pérez", required = true)
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "juan.perez@example.com", required = true)
    private String email;

    @Schema(description = "Contraseña del usuario", example = "12345678", required = true)
    private String password;

    @Schema(description = "Rol del usuario", example = "USER", required = true)
    private String rol;

    public CrearUsuarioRequest() {
    }

    public CrearUsuarioRequest(String nombre, String email, String password, String rol) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
