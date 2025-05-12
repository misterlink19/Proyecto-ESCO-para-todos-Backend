package es.uah.acuario.escoparatodos.dto;

import java.time.LocalDateTime;

public class MessageResponseDTO {
    private String username;
    private String content;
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
