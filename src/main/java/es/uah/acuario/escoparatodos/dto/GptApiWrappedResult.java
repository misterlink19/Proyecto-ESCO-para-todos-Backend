package es.uah.acuario.escoparatodos.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.Serializable;

@JsonDeserialize(using = GptApiWrappedResultDeserializer.class)
public class GptApiWrappedResult implements Serializable {
    private String id;
    private String name;
    private String description;
    private double nameDistance;
    private double descriptionDistance;
    private double meanDistance;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDescriptionDistance() {
        return descriptionDistance;
    }

    public void setDescriptionDistance(double descriptionDistance) {
        this.descriptionDistance = descriptionDistance;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getMeanDistance() {
        return meanDistance;
    }

    public void setMeanDistance(double meanDistance) {
        this.meanDistance = meanDistance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getNameDistance() {
        return nameDistance;
    }

    public void setNameDistance(double nameDistance) {
        this.nameDistance = nameDistance;
    }
}
