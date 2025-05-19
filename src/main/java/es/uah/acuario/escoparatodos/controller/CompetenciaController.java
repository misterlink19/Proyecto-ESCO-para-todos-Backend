package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.model.Competencia;
import es.uah.acuario.escoparatodos.service.CompetenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/competencias")
@Tag(name = "Competencias", description = "API para gestionar competencias del sistema")
public class CompetenciaController {

    private final CompetenciaService competenciaService;

    public CompetenciaController(CompetenciaService competenciaService) {
        this.competenciaService = competenciaService;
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
}