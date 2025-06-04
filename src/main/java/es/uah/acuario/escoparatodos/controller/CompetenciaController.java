package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.model.Competencia;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.service.CompetenciaService;
import es.uah.acuario.escoparatodos.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/competencias")
@Tag(name = "Competencias", description = "API para gestionar competencias del sistema")
public class CompetenciaController {

    private final CompetenciaService competenciaService;
    private final UsuarioService usuarioService;

    public CompetenciaController(CompetenciaService competenciaService, UsuarioService usuarioService) {
        this.competenciaService = competenciaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las competencias")
    public List<Competencia> listarTodas() {
        return competenciaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una competencia por ID")
    public Competencia obtenerPorId(@PathVariable String id) {
        return competenciaService.obtenerPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear una nueva competencia")
    public Competencia crear(@RequestBody Competencia competencia) {
        return competenciaService.guardar(competencia);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una competencia por ID")
    public void eliminar(@PathVariable String id) {
        competenciaService.eliminar(id);
    }

    @PostMapping("/asignar")
    @Operation(summary = "Asignar competencia a un Usuario autenticado")
    public ResponseEntity<Void> asignarCompetencia(@RequestBody List<String> idsCompetencias, Principal principal) {
        Usuario usuario = usuarioService.findByEmail(principal.getName());

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        for (String idCompetencia : idsCompetencias) {
            Competencia competencia = competenciaService.obtenerPorId(idCompetencia);
            if (competencia != null) {
                usuario.getCompetencias().add(competencia);
            }
        }

        usuarioService.save(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/eliminar")
    @Operation(summary = "Eliminar competencia de un Usuario autenticado")
    public ResponseEntity<Void> eliminarCompetencia(@RequestBody List<String> idsCompetencias, Principal principal) {
        Usuario usuario = usuarioService.findByEmail(principal.getName());

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        for (String idCompetencia : idsCompetencias) {
            Competencia competencia = competenciaService.obtenerPorId(idCompetencia);
            if (competencia != null) {
                usuario.getCompetencias().remove(competencia);
            }
        }

        usuarioService.save(usuario);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}