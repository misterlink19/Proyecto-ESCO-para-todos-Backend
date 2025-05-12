package es.uah.acuario.escoparatodos.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
public class MensajeId implements Serializable {

    private String usuario;
    private LocalDateTime fecha;
    private Long idForo;

    public MensajeId() {}

    public MensajeId(String usuario, LocalDateTime fecha, Long idForo) {
        this.usuario = usuario;
        this.fecha = fecha;
        this.idForo = idForo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MensajeId that)) return false;
        return Objects.equals(usuario, that.usuario) && Objects.equals(fecha, that.fecha) && Objects.equals(idForo, that.idForo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuario, fecha, idForo);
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
}

