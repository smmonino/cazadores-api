package model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase GeneroRecord
 * Clase que representa al género
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 10/02/2026
 */
public record GeneroRecord(
        @JsonProperty("id")int id,
        @JsonProperty("name")String genre) {
}
