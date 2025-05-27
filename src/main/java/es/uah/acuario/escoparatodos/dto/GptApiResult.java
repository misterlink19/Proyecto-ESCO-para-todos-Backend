package es.uah.acuario.escoparatodos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Resultado individual de la búsqueda.")
public class GptApiResult {

    @Schema(description = "ID interno del resultado.")
    private String id;

    @Schema(description = "Descripción del resultado.")
    private String description;

    @Schema(description = "Distancia semántica promedio.")
    private double avgDistance;

    @Schema(description = "Nombre de la competencia.")
    private String competenceName;

    @Schema(description = "Distancia semántica de la descripción (solo si aplica).")
    private Double descriptionDistance;

    @Schema(description = "Distancia semántica del nombre (solo si aplica).")
    private Double nameDistance;

    public double getAvgDistance() {
        return avgDistance;
    }

    public void setAvgDistance(double avgDistance) {
        this.avgDistance = avgDistance;
    }

    public String getCompetenceName() {
        return competenceName;
    }

    public void setCompetenceName(String competenceName) {
        this.competenceName = competenceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getDescriptionDistance() {
        return descriptionDistance;
    }

    public void setDescriptionDistance(Double descriptionDistance) {
        this.descriptionDistance = descriptionDistance;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Double getNameDistance() {
        return nameDistance;
    }

    public void setNameDistance(Double nameDistance) {
        this.nameDistance = nameDistance;
    }
}
