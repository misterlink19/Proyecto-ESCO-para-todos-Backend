package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "AuthRequest", description = "Credenciales para autenticación del usuario")
public class AuthRequest {

    @Schema(description = "Correo electrónico del usuario", example = "escoparatodos@gmail.com", required = true)
    private String email;

    @Schema(description = "Contraseña del usuario", example = "mypasswordnosecure", required = true)
    private String password;

    public AuthRequest(String email, String password) {
        this.email = email;
        this.password = password;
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
}
