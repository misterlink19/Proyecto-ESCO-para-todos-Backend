package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Schema(name = "Ocupacion", description = "Entidad que representa una ocupación profesional")
public class Ocupacion {

    @Id
    @Column(length = 36)
    @Schema(description = "Identificador UUID de la ocupación", example = "uuid-abc123", required = true)
    private String id;

    @Schema(description = "Código ISCO de la ocupación", example = "2330")
    private String codigoIsco;

    @Column(columnDefinition = "TEXT")
    @Schema(description = "Descripción completa de la ocupación")
    private String descripcion;

    @Schema(description = "Nombre de la ocupación", example = "Profesor de secundaria")
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_padre")
    @Schema(description = "Ocupación padre en la jerarquía, si existe")
    private Ocupacion ocupacionPadre;

    @OneToMany(mappedBy = "ocupacion", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "Relaciones con competencias")
    @JsonIgnoreProperties(value = {"ocupacion", "competencia"})
    private Set<OcupacionCompetencia> competencias = new HashSet<>();

    public Ocupacion() {}

    public Ocupacion(String id, String codigoIsco, String descripcion, String nombre, Ocupacion ocupacionPadre) {
        this.id = id;
        this.codigoIsco = codigoIsco;
        this.descripcion = descripcion;
        this.nombre = nombre;
        this.ocupacionPadre = ocupacionPadre;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCodigoIsco() { return codigoIsco; }
    public void setCodigoIsco(String codigoIsco) { this.codigoIsco = codigoIsco; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Ocupacion getOcupacionPadre() { return ocupacionPadre; }
    public void setOcupacionPadre(Ocupacion ocupacionPadre) { this.ocupacionPadre = ocupacionPadre; }

    public Set<OcupacionCompetencia> getCompetencias() { return competencias; }
    public void setCompetencias(Set<OcupacionCompetencia> competencias) { this.competencias = competencias; }
}