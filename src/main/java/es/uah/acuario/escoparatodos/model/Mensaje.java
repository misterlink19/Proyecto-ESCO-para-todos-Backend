package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Schema(name = "Mensaje", description = "Entidad que representa un mensaje publicado dentro de un foro")
public class Mensaje {

    @EmbeddedId
    @Schema(description = "Identificador compuesto del mensaje (usuario y timestamp)", required = true)
    private MensajeId id;

    @Schema(description = "Contenido del mensaje publicado por el usuario", example = "Estoy de acuerdo con lo que dices.", required = true)
    private String contenido;

    @ManyToOne
    @MapsId("idForo")
    @JoinColumn(name = "foro_id")
    @JsonIgnore
    @Schema(description = "Foro al que pertenece el mensaje (relación interna)", hidden = true)
    private Foro foro;

    public Mensaje() {}

    public Mensaje(MensajeId id, String contenido, Foro foro) {
        this.id = id;
        this.contenido = contenido;
        this.foro = foro;
    }

    public MensajeId getId() {
        return id;
    }

    public void setId(MensajeId id) {
        this.id = id;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public Foro getForo() {
        return foro;
    }

    public void setForo(Foro foro) {
        this.foro = foro;
    }
}
