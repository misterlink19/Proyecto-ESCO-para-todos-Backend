package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
@Schema(name = "MensajeId", description = "Identificador compuesto del mensaje que incluye usuario, fecha y foro")
public class MensajeId implements Serializable {

    @Schema(description = "Correo del usuario que publicó el mensaje", example = "escoparatodos@gmail.com", required = true)
    private String usuario;

    @Schema(description = "Fecha y hora exacta en que se publicó el mensaje", example = "2025-05-15T14:23:00", required = true)
    private LocalDateTime fecha;

    @Schema(description = "ID del foro al que pertenece el mensaje", example = "3", required = true)
    private Long idForo;

    public MensajeId() {}

    public MensajeId(String usuario, LocalDateTime fecha, Long idForo) {
        this.usuario = usuario;
        this.fecha = fecha;
        this.idForo = idForo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Long getIdForo() {
        return idForo;
    }

    public void setIdForo(Long idForo) {
        this.idForo = idForo;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MensajeId that)) return false;
        return Objects.equals(usuario, that.usuario) &&
                Objects.equals(fecha, that.fecha) &&
                Objects.equals(idForo, that.idForo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuario, fecha, idForo);
    }
}
