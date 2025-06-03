package es.uah.acuario.escoparatodos.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dato estadístico diario")
public class DatoDiarioDTO {

    @Schema(description = "Fecha", example = "2025-05-20")
    public LocalDate fecha;

    @Schema(description = "Cantidad asociada a la fecha", example = "8")
    public long cantidad;

    public DatoDiarioDTO(){
    }
    public DatoDiarioDTO(LocalDate fecha, long cantidad){
        this.fecha=fecha;
        this.cantidad=cantidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public long getCantidad() {
        return cantidad;
    }
    public void setCantidad(long cantidad) {
        this.cantidad = cantidad;
    }
}
