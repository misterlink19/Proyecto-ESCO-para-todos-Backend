package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Schema(name = "Foro", description = "Entidad que representa un foro de discusión entre usuarios")
public class Foro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del foro", example = "1")
    private Long id;

    @Schema(description = "Fecha y hora de la creación del foro", example = "2025-05-01T10:15:30")
    private LocalDateTime fechaCreacion;

    @Schema(description = "Fecha y hora de la última actualización del foro", example = "2025-05-15T12:34:56")
    private LocalDateTime lastUpdate;

    @Schema(description = "Título del foro", example = "Foro acerca de ESCO", required = true)
    private String titulo;

    @Schema(description = "Descripción del foro", example = "Discusión sobre la protección de Datos", required = true)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "autor_username")
    @Schema(description = "Usuario que creó el foro", required = true)
    private Usuario autor;

    @OneToMany(mappedBy = "foro", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    @Schema(description = "Lista de mensajes publicados en el foro (oculta en la documentación)", hidden = true)
    private List<Mensaje> mensajes;

    @ManyToMany
    @JoinTable(
            name = "foro_suscripciones",
            joinColumns = @JoinColumn(name = "foro_id"),
            inverseJoinColumns  = @JoinColumn(name = "usuario_username")
    )
    @JsonIgnore
    @Schema(description = "Lista de usuarios suscritos al foro (oculta en la documentación)", hidden = true)
    private List<Usuario> suscriptores = new ArrayList<>();

    public Foro() {
        this.fechaCreacion = LocalDateTime.now();
        this.lastUpdate = LocalDateTime.now();
    }

    public Foro(String titulo, String descripcion, Usuario autor) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.autor = autor;
        this.fechaCreacion = LocalDateTime.now();
        this.lastUpdate = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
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

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public List<Mensaje> getMensajes() {
        return mensajes;
    }

    public void setMensajes(List<Mensaje> mensajes) {
        this.mensajes = mensajes;
    }

    public List<Usuario> getSuscriptores() {
        return suscriptores;
    }

    public void setSuscriptores(List<Usuario> suscriptores) {
        this.suscriptores = suscriptores;
    }
}
