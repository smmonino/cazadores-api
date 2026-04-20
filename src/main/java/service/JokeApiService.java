package service;

import model.JokeRecord;
import tools.jackson.databind.JsonNode;
import util.HttpUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Clase JokeApiService
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 05/02/2026
 */
public class JokeApiService {
    private static final String JOKE_BASE_URL = "https://v2.jokeapi.dev/joke/";

    /**
     * Método que hace una llamad a ala JOKE API para obtener jokes según una caregoría elegida, el tipo de joke por partes y la cantidad
     * @param querys
     * @return
     */
    public static List<JokeRecord> obtenerJokes(Map<String, String> querys){
        List<JokeRecord> jokes = new ArrayList<>();
        String category = querys.get("category");
        String type = querys.get("type");
        int amount = Integer.parseInt(querys.get("amount"));
        try{
            String json = HttpUtil.get(JOKE_BASE_URL+category+"?"+"type="+type+"&"+"amount="+amount, Map.of());
            JsonNode root = HttpUtil.MAPPER.readTree(json);
            boolean error = root.get("error").asBoolean();
            if(error) return jokes;
            JsonNode jokeNode = root.get("jokes");
            for (JsonNode node : jokeNode) {
                jokes.add(new JokeRecord(
                        node.path("category").asString(""),
                        node.path("type").asString(""),
                        node.path("joke").asString(""),
                        node.path("setup").asString(""),
                        node.path("delivery").asString(""))
                );
            }
        }catch(Exception e){e.printStackTrace();}
        return jokes;
    }
}
