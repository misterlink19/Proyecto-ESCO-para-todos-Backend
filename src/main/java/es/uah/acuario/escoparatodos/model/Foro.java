package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Foro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime lastUpdate;

    private String titulo;

    private String descripcion;

    @OneToMany(mappedBy = "foro", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Mensaje> mensajes;

    @ManyToMany
    @JoinTable(
        name = "foro_suscripciones",
        joinColumns = @JoinColumn(name = "foro_id"),
        inverseJoinColumns  = @JoinColumn(name = "usuario_username")
    )
    @JsonIgnore
    private List<Usuario> suscriptores = new ArrayList<>();

    public Foro() {
        this.lastUpdate = LocalDateTime.now();
    }

    public Foro(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.lastUpdate = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Mensaje> getMensajes() {
        return mensajes;
    }

    public void setMensajes(List<Mensaje> mensajes) {
        this.mensajes = mensajes;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<Usuario> getSuscriptores() {
        return suscriptores;
    }
    public void setSuscriptores(List<Usuario> suscriptores) {
        this.suscriptores = suscriptores;
    }
}
