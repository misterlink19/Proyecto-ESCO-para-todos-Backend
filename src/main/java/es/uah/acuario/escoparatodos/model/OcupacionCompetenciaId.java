package es.uah.acuario.escoparatodos.model;

import java.io.Serializable;
import java.util.Objects;

public class OcupacionCompetenciaId implements Serializable {
    private String ocupacionId;
    private String competenciaId;

    public OcupacionCompetenciaId() {}

    public OcupacionCompetenciaId(String ocupacionId, String competenciaId) {
        this.ocupacionId = ocupacionId;
        this.competenciaId = competenciaId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OcupacionCompetenciaId that = (OcupacionCompetenciaId) o;
        return Objects.equals(ocupacionId, that.ocupacionId) &&
                Objects.equals(competenciaId, that.competenciaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ocupacionId, competenciaId);
    }
}
