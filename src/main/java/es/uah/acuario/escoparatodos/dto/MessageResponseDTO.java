package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(name = "MessageResponseDTO", description = "DTO que representa la respuesta de un mensaje enviado en el foro")
public class MessageResponseDTO {

    @Schema(description = "Nombre de usuario del autor del mensaje", example = "escoparatodos@gmail.com", required = true)
    private String username;

    @Schema(description = "Contenido del mensaje", example = "Este es un mensaje de prueba en el foro.", required = true)
    private String content;

    @Schema(description = "Fecha y hora en que se envió el mensaje", example = "2024-12-01T15:30:00", required = true)
    private LocalDateTime timestamp;

    public MessageResponseDTO() {}

    public MessageResponseDTO(String username, String content, LocalDateTime timestamp) {
        this.username = username;
        this.content = content;
        this.timestamp = timestamp;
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

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
