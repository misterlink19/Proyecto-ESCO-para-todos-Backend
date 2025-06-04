package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para respuestas de error estándar")
public class ErrorResponse {
    @Schema(description = "Mensaje descriptivo del error", example = "Credenciales inválidas. Por favor, verifica tu correo y contraseña.")
    private String message;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}