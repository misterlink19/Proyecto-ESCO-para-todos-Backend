package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;


    private String nombre;

    private String email;

    @JsonIgnore
    private String password;

    private String rol;

    @ManyToMany(mappedBy = "suscriptores")
    private List<Foro> forosSuscritos = new ArrayList<>();

    public Usuario(Long id, String password, String rol, String email, String nombre) {
        this.id = id;
        this.password = password;
        this.rol = rol;
        this.email = email;
        this.nombre = nombre;
    }

    public Usuario() {

    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Foro> getForosSuscritos() {
        return forosSuscritos;
    }

    public void setForosSuscritos(List<Foro> forosSuscritos) {
        this.forosSuscritos = forosSuscritos;
    }
}
