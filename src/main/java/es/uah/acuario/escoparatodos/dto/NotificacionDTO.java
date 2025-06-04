package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "NotificacionDTO", description = "Representa una notificación enviada a un usuario")
public class NotificacionDTO {

    @Schema(description = "Texto de la notificación", example = "Nuevo mensaje en el foro de ESCO", required = true)
    private String texto;
    @Schema(description = "Id del Foro", example = "7", required = true)
    private Long foroId;

    public NotificacionDTO() {}

    public NotificacionDTO(String texto, Long foroId) {
        this.texto = texto;
        this.foroId = foroId;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Long getForoId() {
        return foroId;
    }
    public void setForoId(Long foroId) {
        this.foroId = foroId;
    }
}
