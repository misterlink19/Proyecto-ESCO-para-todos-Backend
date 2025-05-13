package es.uah.acuario.escoparatodos.dto;

public class FormularioConsultaRequest {

    private String nombre;
    private String usuario;
    private String asunto;
    private String mensaje;

    public FormularioConsultaRequest(String nombre, String usuario, String asunto, String mensaje) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }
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
