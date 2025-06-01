package es.uah.acuario.escoparatodos.service;

import es.uah.acuario.escoparatodos.dto.CrearUsuarioRequest;
import es.uah.acuario.escoparatodos.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioService {
    Usuario registrar(CrearUsuarioRequest usuario);
    UserDetails cargarPorEmail(String email);
    Usuario findByEmail(String email);
    void save(Usuario usuario);
}

