package es.uah.acuario.escoparatodos.model;

import jakarta.persistence.*;

@Entity
public class Mensaje {

    @EmbeddedId
    private MensajeId id;

    private String contenido;

    @ManyToOne
    @MapsId("idForo")
    @JoinColumn(name = "foro_id")
    private Foro foro;


    public Mensaje() {}

    public Mensaje(MensajeId id, String contenido, Foro foro) {
        this.id = id;
        this.contenido = contenido;
    }
    public String getContenido() {
        return contenido;
    }
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    public MensajeId getId() {
        return id;
    }
    public void setId(MensajeId id) {
        this.id = id;
    }
    public Foro getForo() {
        return foro;
    }
    public void setForo(Foro foro) {
        this.foro = foro;
    }
}
