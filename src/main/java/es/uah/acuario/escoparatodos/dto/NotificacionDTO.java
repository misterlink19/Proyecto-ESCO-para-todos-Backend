package es.uah.acuario.escoparatodos.dto;

public class NotificacionDTO {
    private String texto;

    public NotificacionDTO() {}

    public NotificacionDTO(String text) {
        this.texto = text;
    }

    public String getText() {
        return texto;
    }

    public void setText(String text) {
        this.texto = text;
    }
}
