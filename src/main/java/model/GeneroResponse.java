package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Clase GeneroResponse
 * Clase que representa el JSON de generos
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 10/02/2026
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeneroResponse(
        @JsonProperty("genres")List<GeneroRecord> generos) {

}
