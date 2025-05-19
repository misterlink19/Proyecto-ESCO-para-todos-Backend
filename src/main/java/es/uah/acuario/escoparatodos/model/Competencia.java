package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Schema(name = "Competencia", description = "Representa una habilidad o competencia del marco ESCO")
public class Competencia {

    @Id
    @Column(length = 36)
    @Schema(description = "Identificador UUID de la competencia", example = "uuid-1234", required = true)
    private String id;

    @Schema(description = "Nombre de la competencia", example = "Comunicación efectiva")
    private String nombre;

    @Schema(description = "Tipo de competencia", example = "skill", required = true)
    private String tipo;

    @Column(columnDefinition = "TEXT")
    @Schema(description = "Descripción de la competencia")
    private String descripcion;

    @OneToMany(mappedBy = "competencia", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "Relaciones con ocupaciones")
    @JsonIgnore
    private Set<OcupacionCompetencia> ocupaciones = new HashSet<>();

    public Competencia() {}

    public Competencia(String id, String nombre, String tipo, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Set<OcupacionCompetencia> getOcupaciones() { return ocupaciones; }
    public void setOcupaciones(Set<OcupacionCompetencia> ocupaciones) { this.ocupaciones = ocupaciones; }
}