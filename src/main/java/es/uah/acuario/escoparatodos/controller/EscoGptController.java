package es.uah.acuario.escoparatodos.controller;

import es.uah.acuario.escoparatodos.dto.GptApiRequest;
import es.uah.acuario.escoparatodos.dto.GptApiResponse;
import es.uah.acuario.escoparatodos.model.PeticionGptHistorico;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.repository.UsuarioRepository;
import es.uah.acuario.escoparatodos.service.EscoGptService;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class EscoGptController {

    private final EscoGptService escoGptService;
    private final UsuarioRepository usuarioRepository;
    public EscoGptController(EscoGptService escoGptService, UsuarioRepository usuarioRepository) {
        this.escoGptService = escoGptService;
        this.usuarioRepository = usuarioRepository;
    }


    @PostMapping("/submit")
    @Operation(
            summary = "Consulta a la API UAH-ESCOGPT",
            description = "Realiza una búsqueda semántica enviando datos a la API externa.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Consulta realizada con éxito",
                            content = @Content(schema = @Schema(implementation = GptApiResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Solicitud inválida", useReturnTypeSchema = false, content = @Content()),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", useReturnTypeSchema = false, content = @Content())
            }
    )
    public GptApiResponse submit(@RequestBody GptApiRequest request, Principal principal) {
        String email = principal.getName();
        return escoGptService.submitQuery(request, email);
    }

    @GetMapping("/historico")
    @Operation(summary = "Obtener historial de un usuario")
    public List<PeticionGptHistorico> getHistoricoByUsuario( Principal principal) {
        String email = principal.getName();
        return escoGptService.getHistoricoByUsuario(email);
    }
}
