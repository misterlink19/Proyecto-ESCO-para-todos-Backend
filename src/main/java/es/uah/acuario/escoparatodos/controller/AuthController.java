package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.config.security.jwt.JwtUtil;
import es.uah.acuario.escoparatodos.dto.AuthRequest;
import es.uah.acuario.escoparatodos.dto.AuthResponse;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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

@Tag(name = "Autenticación", description = "Operaciones de login y registro")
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
    @Operation(summary = "Registrar usuario", description = "Registra un nuevo usuario en el sistema")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario registrado exitosamente",
                    content = @Content(
                            schema = @Schema(implementation = Usuario.class),
                            mediaType = "application/json"
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida",  useReturnTypeSchema = false, content = @Content()),
            @ApiResponse(responseCode = "500", description = "Error interno",  useReturnTypeSchema = false, content = @Content())
    })
    @PostMapping("/register")
    public ResponseEntity<Usuario> registro(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.registrar(usuario));
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica al usuario y devuelve un token JWT si las credenciales son válidas")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Autenticación exitosa, token generado",
                    content = @Content(
                            schema = @Schema(implementation = AuthResponse.class),
                            mediaType = "application/json"
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas",  useReturnTypeSchema = false, content = @Content()),
            @ApiResponse(responseCode = "500", description = "Error interno",  useReturnTypeSchema = false, content = @Content())
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        String token = jwtUtil.generarToken(req.getEmail());
        logService.info("Usuario Logueado: " + req.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }

}