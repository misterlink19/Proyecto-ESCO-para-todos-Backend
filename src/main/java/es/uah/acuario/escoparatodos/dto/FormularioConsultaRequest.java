package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "FormularioConsultaRequest", description = "DTO para enviar una consulta mediante el formulario de contacto")
public class FormularioConsultaRequest {

    @Schema(description = "Nombre del usuario que envía la consulta", example = "Javier Antoranz", required = true)
    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "escoparatodos@gmail.com", required = true)
    @NotBlank(message = "El correo no puede estar vacío")
    @Email(message = "El correo debe tener un formato válido")
    private String usuario;

    @Schema(description = "Asunto del mensaje", example = "Solicitud de información", required = true)
    @NotBlank(message = "El asunto no puede estar vacío")
    private String asunto;

    @Schema(description = "Cuerpo del mensaje enviado por el usuario", example = "Quiero saber más sobre sus servicios.", required = true)
    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;

    public FormularioConsultaRequest(String nombre, String usuario, String asunto, String mensaje) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }

    // Getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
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
