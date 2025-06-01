package es.uah.acuario.escoparatodos.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import es.uah.acuario.escoparatodos.dto.GptApiRequest;
import es.uah.acuario.escoparatodos.dto.GptApiResponse;
import es.uah.acuario.escoparatodos.model.PeticionGptHistorico;

import java.util.List;

public interface EscoGptService {
    GptApiResponse submitQuery(GptApiRequest request,String email);

    List<PeticionGptHistorico> getHistoricoByUsuario(String email);
}
