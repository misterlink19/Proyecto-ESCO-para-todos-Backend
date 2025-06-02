package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.*;
import es.uah.acuario.escoparatodos.model.Competencia;
import es.uah.acuario.escoparatodos.model.Ocupacion;
import es.uah.acuario.escoparatodos.model.OcupacionCompetencia;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.CompetenciaService;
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
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.*;

@Tag(name = "Datos Usuario", description = "Operaciones para obtener datos del usuario")
@RestController
@RequestMapping("/datos")
public class UsuarioController {

    private final UsuarioService usuarioService;

    private final CompetenciaService competenciaService;

    @Autowired
    private LogService logService;

    public UsuarioController(UsuarioService usuarioService, CompetenciaService competenciaService) {
        this.usuarioService = usuarioService;
        this.competenciaService = competenciaService;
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

    @Operation(summary = "Obtener datos de un usuario por ID", description = "Devuelve la información detallada de un usuario específico por su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos del usuario obtenidos correctamente",
                    content = @Content(schema = @Schema(implementation = DatosUsuarioDTO.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content()),
            @ApiResponse(responseCode = "401", description = "No autorizado", content = @Content())
    })
    @GetMapping("/{id}")
    public ResponseEntity<DatosUsuarioDTO> getUsuarioPorId(@PathVariable Integer id) {
        Optional<Usuario> usuarioOptional = usuarioService.findById(id);

        if (usuarioOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuario = usuarioOptional.get();
        DatosUsuarioDTO dto = new DatosUsuarioDTO(usuario);

        Set<Ocupacion> ocupacionesUnicas = new HashSet<>();

        if (usuario.getCompetencias() != null) {
            for (Competencia competencia : usuario.getCompetencias()) {
                Set<OcupacionCompetencia> relaciones = competencia.getOcupaciones();
                if (relaciones != null) {
                    for (OcupacionCompetencia oc : relaciones) {
                        if (oc.getOcupacion() != null) {
                            ocupacionesUnicas.add(oc.getOcupacion());
                        }
                    }
                }
            }
        }

        dto.setOcupacionesSugeridas(new ArrayList<>(ocupacionesUnicas));

        return ResponseEntity.ok(dto);
    }


    @Operation(summary = "Buscar usuarios por nombre o email", description = "Devuelve una lista de usuarios que coincidan con los filtros opcionales proporcionados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista filtrada de usuarios",
                    content = @Content(schema = @Schema(implementation = DatosUsuarioDTO.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "No autorizado", content = @Content())
    })
    @GetMapping("/usuarios")
    public ResponseEntity<?> listarUsuarios(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String email
    ) {
        List<Usuario> usuarios = usuarioService.findAll();
        if (nombre != null || email != null) {
            return ResponseEntity.ok(usuarios.stream()
                    .filter(u -> (nombre == null || u.getNombre().toLowerCase().contains(nombre.toLowerCase())) &&
                            (email == null || u.getEmail().toLowerCase().contains(email.toLowerCase())))
                    .map(DatosUsuarioDTO::new)
                    .toList());
        } else {
            return ResponseEntity.ok(usuarios.stream()
                    .map(DatosUsuarioDTO::new)
                    .toList());
        }
    }
}
