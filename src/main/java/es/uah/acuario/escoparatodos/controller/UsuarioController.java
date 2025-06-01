package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.config.security.jwt.JwtUtil;
import es.uah.acuario.escoparatodos.dto.*;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.LogService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Tag(name = "Datos Usuario", description = "Operaciones para obtener datos del usuario")
@RestController
@RequestMapping("/datos")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    private LogService logService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Obtener datos del usuario autenticado", description = "Devuelve la información del usuario logueado a partir del token JWT")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos del usuario obtenidos correctamente",
                    content = @Content(schema = @Schema(implementation = DatosUsuarioDTO.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "Token inválido o no autorizado", content = @Content())
    })
    @GetMapping()
    public ResponseEntity<DatosUsuarioDTO> getUsuarioActual(Principal principal) {
        if (principal == null || principal.getName() == null) {
            return ResponseEntity.status(401).build();
        }
        Usuario usuario = usuarioService.findByEmail(principal.getName());

        if (usuario == null) {
            return ResponseEntity.status(404).build();
        }

        DatosUsuarioDTO dto = new DatosUsuarioDTO(usuario);
        return ResponseEntity.ok(dto);
    }

}
