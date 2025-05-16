package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "NotificacionDTO", description = "Representa una notificación enviada a un usuario")
public class NotificacionDTO {

    @Schema(description = "Texto de la notificación", example = "Nuevo mensaje en el foro de ESCO", required = true)
    private String texto;

    public NotificacionDTO() {}

    public NotificacionDTO(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
