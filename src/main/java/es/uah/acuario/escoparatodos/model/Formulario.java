package es.uah.acuario.escoparatodos.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Schema(name = "Formulario", description = "Entidad que representa un formulario de contacto enviado por un usuario")
public class Formulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del formulario", example = "1", required = true)
    private Long id;

    @Schema(description = "Nombre del usuario que envió el formulario", example = "Amle Martínez", required = true)
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "escoparatodos@gmail.com", required = true)
    private String correo;

    @Schema(description = "Asunto del mensaje", example = "Consulta sobre protección de Datos", required = true)
    private String asunto;

    @Schema(description = "Mensaje del usuario", example = "¿Como tratan los datos en la empresa?", required = true)
    private String mensaje;

    public Formulario() {}

    public Formulario(String asunto, String mensaje, String nombre, String correo) {
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
