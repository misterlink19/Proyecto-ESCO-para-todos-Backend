package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.dto.CrearUsuarioRequest;
import es.uah.acuario.escoparatodos.exception.UsuarioYaExisteException;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.repository.UsuarioRepository;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService, UserDetailsService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    @Autowired
    private LogService logService;

    public UsuarioServiceImpl(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public Usuario registrar(CrearUsuarioRequest request) {
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula ni vacía");
        }
        Optional<Usuario> existente = repo.findByEmail(request.getEmail());
        if (existente.isPresent()) {
            throw new UsuarioYaExisteException("El usuario ya existe");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(encoder.encode(request.getPassword()));
        usuario.setRol(request.getRol());
        usuario.setFechaDeRegistro(LocalDateTime.now());
        Usuario u = repo.save(usuario);
        logService.info("Usuario registrado exitosamente: " + u.getEmail());
        return u;
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario u = repo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("No existe"));
        return new User(u.getEmail(), u.getPassword(), List.of(new SimpleGrantedAuthority("ROLE_" + u.getRol())));
    }

    @Override
    public UserDetails cargarPorEmail(String email) {
        return loadUserByUsername(email);
    }

    @Override
    public Usuario findByEmail(String email) {
        return repo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("No existe"));
    }

    @Override
    public void save(Usuario usuario) {
        repo.save(usuario);
    }

    @Override
    public List<Usuario> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Usuario> findById(Integer id) {
        return repo.findById(id);
    }
}
