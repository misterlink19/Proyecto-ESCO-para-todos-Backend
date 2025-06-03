package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.ForoRequest;
import es.uah.acuario.escoparatodos.dto.MessageResponseDTO;
import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.ForoService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "Foro", description = "Operaciones del foro de discusión")
@RestController
@RequestMapping("/foros")
public class ForoController {

    private final ForoService foroService;
    private final UsuarioService usuarioService;

    public ForoController(ForoService foroService, UsuarioService usuarioService) {
        this.foroService = foroService;
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Listar foros")
    @ApiResponse(responseCode = "200", description = "Lista de foros obtenida correctamente")
    @GetMapping
    public ResponseEntity<List<Foro>> listarForos() {
        return ResponseEntity.ok(foroService.listarForos());
    }

    @Operation(summary = "Obtener un foro en concreto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Foro encontrado"),
            @ApiResponse(responseCode = "404", description = "Foro no encontrado", useReturnTypeSchema = false, content = @Content())
    })
    @GetMapping("/{id}")
    public ResponseEntity<Foro> obtenerForo(@PathVariable Long id) {
        Foro foro = foroService.obtenerForo(id);
        return foro != null ? ResponseEntity.ok(foro) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Crear un foro")
    @ApiResponse(responseCode = "201", description = "Foro creado correctamente")
    @PostMapping
    public ResponseEntity<Foro> crearForo(@RequestBody ForoRequest foro, Principal principal) {
        Usuario usuario = usuarioService.findByEmail(principal.getName());
        Foro creado = foroService.crearForo(new Foro(foro.getTitulo(), foro.getDescripcion(), usuario));
        return ResponseEntity.status(201).body(creado);
    }

    @Operation(summary = "Eliminar un foro")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Foro eliminado"),
            @ApiResponse(responseCode = "404", description = "Foro no encontrado", useReturnTypeSchema = false, content = @Content())
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarForo(@PathVariable Long id) {
        return foroService.eliminarForo(id) ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

    @Operation(summary = "Suscribirse a un foro")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Suscripción exitosa"),
            @ApiResponse(responseCode = "404", description = "Foro no encontrado", useReturnTypeSchema = false, content = @Content()),
            @ApiResponse(responseCode = "403", description = "Usuario no autenticado", useReturnTypeSchema = false, content = @Content())
    })
    @PostMapping("/{id}/suscribirse")
    public ResponseEntity<Void> suscribirseAForo(@PathVariable Long id, Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new AccessDeniedException("Usuario no autenticado");
        }
        return foroService.suscribirseAForo(id, principal.getName()) ?
                ResponseEntity.ok().build() :
                ResponseEntity.notFound().build();
    }

    @Operation(summary = "Listar suscriptores de un foro")
    @ApiResponse(responseCode = "200", description = "Lista de suscriptores devuelta correctamente")
    @GetMapping("/{id}/suscriptores")
    public ResponseEntity<List<Usuario>> getSuscriptores(@PathVariable Long id) {
        return ResponseEntity.ok(foroService.getSuscriptores(id));
    }

    @Operation(summary = "Cancelar una suscripción")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Suscripción cancelada"),
            @ApiResponse(responseCode = "404", description = "No se encontró la suscripción", useReturnTypeSchema = false, content = @Content()),
            @ApiResponse(responseCode = "403", description = "Usuario no autenticado", useReturnTypeSchema = false, content = @Content())
    })
    @DeleteMapping("/{id}/suscripcion")
    public ResponseEntity<Void> cancelarSuscripcion(@PathVariable Long id, Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new AccessDeniedException("Usuario no autenticado");
        }
        return foroService.cancelarSuscripcion(id, principal.getName()) ?
                ResponseEntity.ok().build() :
                ResponseEntity.notFound().build();
    }

    @Operation(summary = "Listar mensajes de un foro")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mensajes devueltos correctamente"),
            @ApiResponse(responseCode = "404", description = "Foro no encontrado o sin mensajes", useReturnTypeSchema = false, content = @Content())
    })
    @GetMapping("/{id}/mensajes")
    public ResponseEntity<List<MessageResponseDTO>> listarMensajesDeForo(@PathVariable Long id) {
        List<Mensaje> mensajes = foroService.listarMensajeDeForo(id);
        List<MessageResponseDTO> response = new ArrayList<>();
        mensajes.forEach(mensaje -> {
            response.add(new MessageResponseDTO(mensaje.getId().getUsuario(),mensaje.getContenido(),mensaje.getId().getFecha(), usuarioService.findByEmail(mensaje.getId().getUsuario()).getNombre()));
        });
        return ResponseEntity.ok(response);
    }
}
