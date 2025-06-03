package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Schema(name = "Usuario", description = "Entidad que representa a un usuario del sistema")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    @Schema(description = "ID interno del usuario (oculto)", hidden = true)
    private Long id;

    @Schema(description = "Nombre completo del usuario", example = "Javier Antoranz", required = true)
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "escoparatodos@gmail.com", required = true)
    private String email;

    @JsonIgnore
    @Schema(description = "Contraseña encriptada del usuario (oculta)")
    private String password;

    @Schema(description = "Rol asignado al usuario", example = "ROLE_USER", required = true)
    private String rol;

    @ManyToMany(mappedBy = "suscriptores")
    @Schema(description = "Foros a los que está suscrito el usuario", accessMode = Schema.AccessMode.READ_ONLY)
    @JsonIgnore
    private List<Foro> forosSuscritos = new ArrayList<>();

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<PeticionGptHistorico> historico = new ArrayList<>();

    @Schema(description = "Fecha y hora del último acceso del usuario", example = "2025-06-01T14:45:00")
    private LocalDateTime ultimoAcceso;

    @Schema(description = "Fecha y hora del último acceso del usuario", example = "2025-06-01T14:45:00")
    private LocalDateTime fechaDeRegistro;

    @ManyToMany
    @JoinTable(
            name = "usuario_competencia",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "competencia_id")
    )
    @Schema(description = "Competencias que posee el usuario")
    @JsonIgnore
    private Set<Competencia> competencias = new HashSet<>();

    public Usuario() {
    }

    public Usuario(Long id, String password, String rol, String email, String nombre) {
        this.id = id;
        this.password = password;
        this.rol = rol;
        this.email = email;
        this.nombre = nombre;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public LocalDateTime getFechaDeRegistro() {
        return fechaDeRegistro;
    }

    public void setFechaDeRegistro(LocalDateTime fechaDeRegistro) {
        this.fechaDeRegistro = fechaDeRegistro;
    }

    public LocalDateTime getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }
}