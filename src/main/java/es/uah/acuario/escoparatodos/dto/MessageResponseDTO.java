package es.uah.acuario.escoparatodos.dto;

import es.uah.acuario.escoparatodos.model.Mensaje;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(name = "MessageResponseDTO", description = "DTO que representa la respuesta de un mensaje enviado en el foro")
public class MessageResponseDTO {

    @Schema(description = "Correo de usuario del autor del mensaje", example = "escoparatodos@gmail.com", required = true)
    private String username;

    @Schema(description = "Nombre de usuario del autor del mensaje", example = "Javier Antoranz", required = true)
    private String nombre;

    @Schema(description = "Contenido del mensaje", example = "Este es un mensaje de prueba en el foro.", required = true)
    private String content;

    @Schema(description = "Fecha y hora en que se envió el mensaje", example = "2024-12-01T15:30:00", required = true)
    private LocalDateTime fechaEnvio;

    public MessageResponseDTO() {}

    public MessageResponseDTO(String username, String content, LocalDateTime timestamp, String nombre) {
        this.username = username;
        this.content = content;
        this.fechaEnvio = timestamp;
        this.nombre = nombre;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime timestamp) {
        this.fechaEnvio = timestamp;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
