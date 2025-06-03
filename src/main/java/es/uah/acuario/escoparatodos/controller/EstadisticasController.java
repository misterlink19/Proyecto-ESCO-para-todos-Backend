package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.DatoDiarioDTO;
import es.uah.acuario.escoparatodos.dto.EstadisticasDashboardDTO;
import es.uah.acuario.escoparatodos.dto.TerminoBusquedaDTO;
import es.uah.acuario.escoparatodos.repository.PeticionGptHistoricoRepository;
import es.uah.acuario.escoparatodos.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.text.similarity.LevenshteinDistance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
@Tag(name = "Estadísticas", description = "Operaciones relacionadas con métricas y estadísticas del sistema")
public class EstadisticasController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private PeticionGptHistoricoRepository historicoRepo;

    @GetMapping("/dashboard")
    @Operation(summary = "Obtener estadísticas generales del dashboard",
            description = "Devuelve métricas como total de usuarios, actividad, búsquedas y registros por día")
    public EstadisticasDashboardDTO obtenerEstadisticas() {
        EstadisticasDashboardDTO dto = new EstadisticasDashboardDTO();

        dto.totalUsuarios = usuarioRepo.count();

        // Usuarios activos por último acceso
        LocalDateTime hace30Dias = LocalDateTime.now().minusDays(30);
        dto.usuariosActivos = usuarioRepo.countUsuariosActivosRecientes(hace30Dias);
        dto.porcentajeActivos = dto.totalUsuarios > 0 ?
                (dto.usuariosActivos * 100.0 / dto.totalUsuarios) : 0;

        dto.administradores = usuarioRepo.countByRol("ADMIN");

        // Obtener y agrupar términos
        List<String> terminos = historicoRepo.findAllTerminos();
        Map<String, Long> agrupados = agruparTerminosSimilares(terminos);

        dto.topBusquedas = agrupados.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(10)
                .map(entry -> {
                    TerminoBusquedaDTO t = new TerminoBusquedaDTO();
                    t.termino = entry.getKey();
                    t.cantidad = entry.getValue();
                    t.porcentaje = (double) entry.getValue() * 100 / terminos.size();
                    return t;
                })
                .toList();

        LocalDateTime desdeBusquedas = LocalDate.now().minusDays(11).atStartOfDay();
        dto.busquedasPorDia = historicoRepo.getBusquedasPorDia(desdeBusquedas)
                .stream().map(obj -> {
                    DatoDiarioDTO d = new DatoDiarioDTO();
                    d.fecha = ((java.sql.Date) obj[0]).toLocalDate();
                    d.cantidad = (Long) obj[1];
                    return d;
                }).toList();
        LocalDateTime desde = LocalDate.now().minusDays(11).atStartOfDay();
        dto.usuariosPorDia = usuarioRepo.getUsuariosPorDia(desde)
                .stream().map(obj -> {
                    DatoDiarioDTO d = new DatoDiarioDTO();
                    d.fecha = ((java.sql.Date) obj[0]).toLocalDate();
                    d.cantidad = (Long) obj[1];
                    return d;
                }).toList();

        return dto;
    }

    private Map<String, Long> agruparTerminosSimilares(List<String> terminos) {
        Map<String, Long> frecuencia = new HashMap<>();
        List<String> etiquetas = new ArrayList<>();
        LevenshteinDistance levenshtein = new LevenshteinDistance();
        int umbral = 3;

        for (String termino : terminos) {
            if (termino == null || termino.isBlank()) continue;
            String normalizado = termino.trim().toLowerCase();
            boolean agrupado = false;

            for (String existente : etiquetas) {
                if (levenshtein.apply(normalizado, existente) <= umbral) {
                    frecuencia.put(existente, frecuencia.get(existente) + 1);
                    agrupado = true;
                    break;
                }
            }

            if (!agrupado) {
                etiquetas.add(normalizado);
                frecuencia.put(normalizado, 1L);
            }
        }

        return frecuencia;
    }


}
