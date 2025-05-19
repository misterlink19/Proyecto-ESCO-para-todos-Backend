package es.uah.acuario.escoparatodos.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@IdClass(OcupacionCompetenciaId.class)
@Schema(name = "OcupacionCompetencia", description = "Relaciona ocupaciones con competencias con un tipo de relación")
public class OcupacionCompetencia {

    @Id
    @Column(length = 36)
    private String ocupacionId;

    @Id
    @Column(length = 36)
    private String competenciaId;

    @ManyToOne
    @JoinColumn(name = "ocupacionId", insertable = false, updatable = false)
    private Ocupacion ocupacion;

    @ManyToOne
    @JoinColumn(name = "competenciaId", insertable = false, updatable = false)
    private Competencia competencia;

    @Schema(description = "Tipo de relación entre la ocupación y la competencia", example = "essential")
    private String tipoRelacion;

    public OcupacionCompetencia() {}

    public OcupacionCompetencia(String ocupacionId, String competenciaId, String tipoRelacion) {
        this.ocupacionId = ocupacionId;
        this.competenciaId = competenciaId;
        this.tipoRelacion = tipoRelacion;
    }

    public String getOcupacionId() { return ocupacionId; }
    public void setOcupacionId(String ocupacionId) { this.ocupacionId = ocupacionId; }

    public String getCompetenciaId() { return competenciaId; }
    public void setCompetenciaId(String competenciaId) { this.competenciaId = competenciaId; }

    public Ocupacion getOcupacion() { return ocupacion; }
    public void setOcupacion(Ocupacion ocupacion) { this.ocupacion = ocupacion; }

    public Competencia getCompetencia() { return competencia; }
    public void setCompetencia(Competencia competencia) { this.competencia = competencia; }

    public String getTipoRelacion() { return tipoRelacion; }
    public void setTipoRelacion(String tipoRelacion) { this.tipoRelacion = tipoRelacion; }
}