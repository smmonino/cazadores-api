package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase MovieRecord
 * Clase que representa la pelícua
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 09/02/2026
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MovieRecord(
        @JsonProperty("title")String title,
        @JsonProperty("overview")String overview,
        @JsonProperty("release_date")String fechaEstreno,
        @JsonProperty("vote_average")double voteAverage,
        @JsonProperty("vote_count")int totalVotes,
        @JsonProperty("popularity") double popularity) {

}
