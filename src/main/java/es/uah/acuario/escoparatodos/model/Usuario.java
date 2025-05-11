package es.uah.acuario.escoparatodos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String nombre;
    @Setter
    private String email;
    @Setter
    private String password;
    @Setter
    private String rol;

    public Usuario(Long id, String password, String rol, String email, String nombre) {
        this.id = id;
        this.password = password;
        this.rol = rol;
        this.email = email;
        this.nombre = nombre;
    }

    public Usuario() {

    }

}
