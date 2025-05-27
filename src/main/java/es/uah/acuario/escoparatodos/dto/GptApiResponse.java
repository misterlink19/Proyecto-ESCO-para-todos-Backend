package es.uah.acuario.escoparatodos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Respuesta de la API externa.")
public class GptApiResponse {

    @Schema(description = "Mensaje del estado de la búsqueda.")
    private String message;

    @Schema(description = "Modelo utilizado para la consulta.")
    private String modelUsed;

    @Schema(description = "Modo de búsqueda utilizado.")
    private int modeUsed;

    @Schema(description = "Tiempo de procesamiento en segundos.")
    private double timeSeconds;

    @Schema(description = "Distancia semántica media de los resultados.")
    private double avgDistance;

    @JsonProperty("response")
    @Schema(description = "Lista de resultados.")
    private List<GptApiWrappedResult> response;


    public double getAvgDistance() {
        return avgDistance;
    }

    public void setAvgDistance(double avgDistance) {
        this.avgDistance = avgDistance;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getModelUsed() {
        return modelUsed;
    }

    public void setModelUsed(String modelUsed) {
        this.modelUsed = modelUsed;
    }

    public int getModeUsed() {
        return modeUsed;
    }

    public void setModeUsed(int modeUsed) {
        this.modeUsed = modeUsed;
    }

    public List<GptApiWrappedResult> getResponse() {
        return response;
    }

    public void setResponse(List<GptApiWrappedResult> response) {
        this.response = response;
    }

    public double getTimeSeconds() {
        return timeSeconds;
    }

    public void setTimeSeconds(double timeSeconds) {
        this.timeSeconds = timeSeconds;
    }
}


