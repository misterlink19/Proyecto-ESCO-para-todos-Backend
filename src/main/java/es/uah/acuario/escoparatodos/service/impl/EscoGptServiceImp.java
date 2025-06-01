package es.uah.acuario.escoparatodos.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import es.uah.acuario.escoparatodos.dto.GptApiRequest;
import es.uah.acuario.escoparatodos.dto.GptApiResponse;
import es.uah.acuario.escoparatodos.model.PeticionGptHistorico;
import es.uah.acuario.escoparatodos.model.Usuario;
import es.uah.acuario.escoparatodos.repository.PeticionGptHistoricoRepository;
import es.uah.acuario.escoparatodos.repository.UsuarioRepository;
import es.uah.acuario.escoparatodos.service.EscoGptService;
import es.uah.acuario.escoparatodos.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

@Service
public class EscoGptServiceImp implements EscoGptService {

    private final RestTemplate restTemplate;

    private final PeticionGptHistoricoRepository repo;
    private final UsuarioRepository usuarioRepository;
    private final PeticionGptHistoricoRepository historicoRepository;
    private final ObjectMapper objectMapper;


    @Autowired
    private LogService logService;

    public EscoGptServiceImp(RestTemplate restTemplate, PeticionGptHistoricoRepository repo, UsuarioRepository usuarioRepository, PeticionGptHistoricoRepository historicoRepository, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.repo = repo;
        this.usuarioRepository = usuarioRepository;
        this.historicoRepository = historicoRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public GptApiResponse submitQuery(GptApiRequest request, String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + email));

        GptApiResponse response = callToExternalApi(request);

        PeticionGptHistorico historico = new PeticionGptHistorico();
        historico.setUsuario(usuario);
        historico.setInput(request.getInput());
        historico.setModel(request.getModel());
        historico.setNumResults(request.getNumResults());
        historico.setSearchMode(request.getSearch_mode());
        historico.setMensajeRespuesta(response.getMessage());
        historico.setAvgDistance(response.getAvgDistance());
        historico.setTimeSeconds(response.getTimeSeconds());
        try {
            historico.setResultadosJson(objectMapper.writeValueAsString(response.getResponse()));
        } catch (JsonProcessingException e) {
            logService.error("Error al serializar el resultado de la petición a JSON: " + e.getMessage());
        }

        historicoRepository.save(historico);

        return response;
    }


    private GptApiResponse callToExternalApi(GptApiRequest request) {
        String url = "http://xsystem.cc.uah.es:8080/api/submit";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<GptApiRequest> entity = new HttpEntity<>(request, headers);
        logService.info("Enviando petición a API de EscoGPT: " + request.toString());
        ResponseEntity<GptApiResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                GptApiResponse.class
        );

        return response.getBody();
    }

    @Override
    public List<PeticionGptHistorico> getHistoricoByUsuario(String email) {
        return usuarioRepository.findByEmail(email)
                .map(usuario -> repo.findByUsuarioIdOrderByTimestampDesc(usuario.getId()))
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + email));
    }

}