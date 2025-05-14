package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.config.security.jwt.JwtUtil;
import es.uah.acuario.escoparatodos.dto.AuthRequest;
import es.uah.acuario.escoparatodos.dto.AuthResponse;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioService usuarioService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    @Autowired
    LogService logService;

    public AuthController(UsuarioService usuarioService, AuthenticationManager authManager, JwtUtil jwtUtil) {
        this.usuarioService = usuarioService;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registro(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.registrar(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        String token = jwtUtil.generarToken(req.getEmail());
        logService.info("Usuario Logueado: " + req.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}