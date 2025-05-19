package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.model.Competencia;
import es.uah.acuario.escoparatodos.model.Ocupacion;
import es.uah.acuario.escoparatodos.model.OcupacionCompetencia;
import es.uah.acuario.escoparatodos.service.OcupacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Ocupacion", description = "Operaciones de ocupacion")
@RestController
@RequestMapping("/ocupaciones")
public class OcupacionController {

    private final OcupacionService ocupacionService;

    public OcupacionController(OcupacionService ocupacionService) {
        this.ocupacionService = ocupacionService;
    }

    @Operation(summary = "Listar ocupaciones")
    @ApiResponse(responseCode = "200", description = "Lista de ocupaciones")
    @GetMapping
    public ResponseEntity<List<Ocupacion>> listarOcupaciones() {
        return ResponseEntity.ok(ocupacionService.ocupaciones());
    }

    @GetMapping("/{id}/competencias")
    @Operation(summary = "Obtiene las competencias asociadas a una ocupación")
    public List<Competencia> obtenerCompetenciasDeOcupacion(@PathVariable String id) {
        Ocupacion ocupacion = ocupacionService.obtenerPorId(id);
        if (ocupacion == null) return List.of();
        return ocupacion.getCompetencias().stream()
                .map(OcupacionCompetencia::getCompetencia)
                .collect(Collectors.toList());
    }
}