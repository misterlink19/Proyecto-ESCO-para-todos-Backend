package es.uah.acuario.escoparatodos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import es.uah.acuario.escoparatodos.model.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Schema(name = "Usuario", description = "DTO del Usuario")
public class DatosUsuarioDTO {

    @Schema(description = "ID interno del usuario (oculto)", hidden = true)
    private Long id;

    @Schema(description = "Nombre completo del usuario", example = "Javier Antoranz", required = true)
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "escoparatodos@gmail.com", required = true)
    private String email;

    @Schema(description = "Rol asignado al usuario", example = "ROLE_USER", required = true)
    private String rol;

    @Schema(description = "Foros a los que está suscrito el usuario", accessMode = Schema.AccessMode.READ_ONLY)
    private List<Foro> forosSuscritos = new ArrayList<>();

    @Schema(description = "Historial de peticiones del usuario", accessMode = Schema.AccessMode.READ_ONLY)
    private List<PeticionGptHistorico> historico = new ArrayList<>();

    @Schema(description = "Competencias que posee el usuario")
    private Set<Competencia> competencias = new HashSet<>();

    @Schema(description = "Ocupaciones sugeridas")
    @JsonIgnoreProperties(value = {"competencias"})
    private List<Ocupacion> ocupacionesSugeridas = new ArrayList<>();

    public DatosUsuarioDTO(Usuario usuario) {
        if (usuario != null) {
            this.id = usuario.getId();
            this.nombre = usuario.getNombre();
            this.email = usuario.getEmail();
            this.rol = usuario.getRol();
            if (usuario.getForosSuscritos() != null) {
                this.forosSuscritos = usuario.getForosSuscritos();
            }
            if (usuario.getHistorico() != null) {
                this.historico = usuario.getHistorico();
            }
            if(usuario.getCompetencias() != null) {
                this.competencias = usuario.getCompetencias();
            }
        }
    }

    // Getters y setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public List<Foro> getForosSuscritos() {
        return forosSuscritos;
    }

    public void setForosSuscritos(List<Foro> forosSuscritos) {
        this.forosSuscritos = forosSuscritos;
    }

    public List<PeticionGptHistorico> getHistorico() {
        return historico;
    }

    public void setHistorico(List<PeticionGptHistorico> historico) {
        this.historico = historico;
    }

    public Set<Competencia> getCompetencias() {
        return competencias;
    }
    public void setCompetencias(Set<Competencia> competencias) {
        this.competencias = competencias;
    }

    public List<Ocupacion> getOcupacionesSugeridas() {
        return ocupacionesSugeridas;
    }

    public void setOcupacionesSugeridas(List<Ocupacion> ocupacionesSugeridas) {
        this.ocupacionesSugeridas = ocupacionesSugeridas;
    }
}
