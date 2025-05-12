package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.repository.ForoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foros")
public class ForoController {

    private final ForoRepository foroRepository;

    public ForoController(ForoRepository foroRepository) {
        this.foroRepository = foroRepository;
    }

    @GetMapping
    public ResponseEntity<List<Foro>> listarForos() {
        return ResponseEntity.ok(foroRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Foro> obtenerForo(@PathVariable Long id) {
        return foroRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Foro> crearForo(@RequestBody Foro foro) {
        return ResponseEntity.ok(foroRepository.save(foro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarForo(@PathVariable Long id) {
        if (foroRepository.existsById(id)) {
            foroRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/mensajes")
    public ResponseEntity<List<Mensaje>> listarMensajesDeForo(@PathVariable Long id) {
        return foroRepository.findById(id)
                .map(foro -> ResponseEntity.ok(foro.getMensajes()))
                .orElse(ResponseEntity.notFound().build());
    }
}