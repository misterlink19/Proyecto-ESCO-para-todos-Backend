package es.uah.acuario.escoparatodos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos de entrada para realizar la consulta a la API externa.")
public class GptApiRequest {

    @Schema(description = "Texto que se quiere buscar.", example = "Work on a team", required = true)
    private String input;

    @Schema(description = "Cantidad de resultados a obtener.", example = "5", required = true)
    private int numResults;

    @Schema(
            description = "Modelo a usar para la búsqueda.",
            example = "all-MiniLM-L6-v2",
            allowableValues = {
                    "all-MiniLM-L6-v2",
                    "all-mpnet-base-v2",
                    "paraphrase-multilingual-MiniLM-L12-v2",
                    "paraphrase-multilingual-mpnet-base-v2"
            }
    )
    private String model;

    @Schema(description = "Modo de búsqueda (0: estándar, 1: solo nombre, 2: solo descripción).", example = "0")
    private int search_mode;

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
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

    public int getSearch_mode() {
        return search_mode;
    }

    public void setSearch_mode(int search_mode) {
        this.search_mode = search_mode;
    }

    @Override
    public String toString() {
        return "GptApiRequest{" +
                "input='" + input + '\'' +
                ", numResults=" + numResults +
                ", model='" + model + '\'' +
                ", search_mode=" + search_mode +
                '}';
    }

}
