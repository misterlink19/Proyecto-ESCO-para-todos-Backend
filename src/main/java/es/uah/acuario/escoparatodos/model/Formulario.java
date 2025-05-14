package es.uah.acuario.escoparatodos.model;

import jakarta.persistence.*;

@Entity
public class Formulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;
    private String asunto;
    private String mensaje;

    public Formulario(String asunto, String mensaje, String nombre, String correo) {
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Formulario() {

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
    public void setCorreo(String usuario) {
        this.correo = usuario;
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