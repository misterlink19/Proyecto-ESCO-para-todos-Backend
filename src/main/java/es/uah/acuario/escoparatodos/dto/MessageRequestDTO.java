package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "MessageRequestDTO", description = "DTO utilizado para enviar un mensaje en el foro mediante WebSocket")
public class MessageRequestDTO {

    @Schema(description = "Contenido del mensaje enviado por el usuario", example = "Hola a todos, ¿cómo están?", required = true)
    @NotBlank(message = "El contenido del mensaje no puede estar vacío")
    private String content;

    public MessageRequestDTO() {}

    public MessageRequestDTO(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
