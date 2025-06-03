package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Información sobre un término de búsqueda")
public class TerminoBusquedaDTO {

    @Schema(description = "Término de búsqueda", example = "desarrollador software")
    public String termino;

    @Schema(description = "Número de veces buscado", example = "156")
    public long cantidad;

    @Schema(description = "Porcentaje respecto al total", example = "18.5")
    public double porcentaje;

    public TerminoBusquedaDTO(String termino, long cantidad, double porcentaje) {
        this.termino = termino;
        this.cantidad = cantidad;
        this.porcentaje = porcentaje;
    }
    public TerminoBusquedaDTO() {}

    public String getTermino() {
        return termino;
    }
    public void setTermino(String termino) {
        this.termino = termino;
    }
    public long getCantidad() {
        return cantidad;
    }
    public void setCantidad(long cantidad) {
        this.cantidad = cantidad;
    }
    public double getPorcentaje() {
        return porcentaje;
    }
    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }
}
