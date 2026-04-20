package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Clase JokeRecord
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 05/02/2026
 */
public record JokeRecord(String category,
                         String type,
                         String joke,
                         String pregunta,
                         String respuesta)
{}
