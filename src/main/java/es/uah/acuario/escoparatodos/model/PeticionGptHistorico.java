package es.uah.acuario.escoparatodos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Schema(name = "PeticionGptHistorico", description = "Registro de una consulta hecha por un usuario")
public class PeticionGptHistorico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID de la petición", example = "1")
    private Long id;

    @Schema(description = "Texto de entrada enviado a la API", example = "Work on a team")
    private String input;

    @Schema(description = "Número de resultados solicitados", example = "5")
    private int numResults;

    @Schema(description = "Modelo usado en la consulta", example = "all-MiniLM-L6-v2")
    private String model;

    @Schema(description = "Modo de búsqueda usado", example = "0")
    private int searchMode;

    @Schema(description = "Mensaje de respuesta devuelto por la API", example = "Data received successfully")
    private String mensajeRespuesta;

    @Schema(description = "Distancia semántica media de la respuesta", example = "0.603")
    private double avgDistance;

    @Schema(description = "Tiempo de respuesta en segundos", example = "0.3974")
    private double timeSeconds;

    @Schema(description = "Fecha y hora de la consulta")
    private LocalDateTime timestamp;

    @Schema(description = "Resultados JSON crudos devueltos por la API", example = "[[\"123\",{\"name\":\"foo\",\"description\":\"bar\"}]]")
    @Column(columnDefinition = "TEXT")
    private String resultadosJson;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @JsonIgnore
    private Usuario usuario;

    @PrePersist
    public void prePersist() {
        this.timestamp = LocalDateTime.now();
    }

    public double getAvgDistance() {
        return avgDistance;
    }

    public void setAvgDistance(double avgDistance) {
        this.avgDistance = avgDistance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getMensajeRespuesta() {
        return mensajeRespuesta;
    }

    public void setMensajeRespuesta(String mensajeRespuesta) {
        this.mensajeRespuesta = mensajeRespuesta;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getNumResults() {
        return numResults;
    }

    public void setNumResults(int numResults) {
        this.numResults = numResults;
    }

    public int getSearchMode() {
        return searchMode;
    }

    public void setSearchMode(int searchMode) {
        this.searchMode = searchMode;
    }

    public double getTimeSeconds() {
        return timeSeconds;
    }

    public void setTimeSeconds(double timeSeconds) {
        this.timeSeconds = timeSeconds;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getResultadosJson() {
        return resultadosJson;
    }
    public void setResultadosJson(String resultadosJson) {
        this.resultadosJson = resultadosJson;
    }
}
