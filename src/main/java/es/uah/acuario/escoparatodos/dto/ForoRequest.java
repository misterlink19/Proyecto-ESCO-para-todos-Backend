package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(name = "ForoRequest", description = "DTO para crear un un foro")
public class ForoRequest {


    @Schema(description = "Título del foro", example = "Foro acerca de ESCO", required = true)
    private String titulo;

    @Schema(description = "Descripción del foro", example = "Discusión sobre la proteccion de Datos", required = true)
    private String descripcion;

    public ForoRequest() {
    }

    public ForoRequest(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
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
}
