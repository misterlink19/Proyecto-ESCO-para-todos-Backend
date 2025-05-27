package es.uah.acuario.escoparatodos.dto;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

public class GptApiWrappedResultDeserializer extends JsonDeserializer<GptApiWrappedResult> {

    @Override
    public GptApiWrappedResult deserialize(JsonParser p, DeserializationContext ctxt)
            throws IOException, JsonProcessingException {

        JsonNode node = p.getCodec().readTree(p);

        String id = node.get(0).asText();
        JsonNode inner = node.get(1);

        GptApiWrappedResult result = new GptApiWrappedResult();
        result.setId(id);
        result.setName(inner.get("name").asText());
        result.setDescription(inner.get("description").asText());
        result.setNameDistance(inner.get("name_distance").asDouble());
        result.setDescriptionDistance(inner.get("description_distance").asDouble());
        result.setMeanDistance(inner.get("mean_distance").asDouble());

        return result;
    }
}
