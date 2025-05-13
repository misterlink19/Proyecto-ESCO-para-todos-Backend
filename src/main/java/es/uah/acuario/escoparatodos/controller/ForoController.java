package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.ForoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/foros")
public class ForoController {

    private final ForoService foroService;

    public ForoController(ForoService foroService) {
        this.foroService = foroService;
    }
    @GetMapping
    public ResponseEntity<List<Foro>> listarForos() {
        return ResponseEntity.ok(foroService.listarForos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Foro> obtenerForo(@PathVariable Long id) {
        Foro foro = foroService.obtenerForo(id);
        if (foro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(foro);
    }

    @PostMapping
    public ResponseEntity<Foro> crearForo(@RequestBody Foro foro) {
        return ResponseEntity.ok(foroService.crearForo(foro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarForo(@PathVariable Long id) {
        if (foroService.eliminarForo(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/suscribirse")
    public ResponseEntity<Void> suscribirseAForo(@PathVariable Long id, Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new AccessDeniedException("Usuario no autenticado");
        }
        if (foroService.suscribirseAForo(id,principal.getName())) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/subscriptores")
    public List<Usuario> getSuscriptores(@PathVariable Long id) {
        return foroService.getSuscriptores(id);
    }

    @DeleteMapping("/{id}/subscripcion")
    public ResponseEntity<?> cancelarSuscripcion(@PathVariable Long id, Principal principal) {
        if (principal == null || principal.getName() == null) {
            throw new AccessDeniedException("Usuario no autenticado");
        }
        if(!foroService.cancelarSuscripcion(id,principal.getName())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }


    @GetMapping("/{id}/mensajes")
    public ResponseEntity<List<Mensaje>> listarMensajesDeForo(@PathVariable Long id) {
        List<Mensaje> mensajes = foroService.listarMensajeDeForo(id);
        if(mensajes == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mensajes);
    }
}