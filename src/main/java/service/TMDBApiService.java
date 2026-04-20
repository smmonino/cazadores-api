package service;

import model.GeneroRecord;
import model.GeneroResponse;
import model.MovieRecord;
import model.MovieResponse;
import tools.jackson.databind.JsonNode;
import util.ConfigUtil;
import util.HttpUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase TMDBApiService
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 06/02/2026
 */
public class TMDBApiService {

    private static final String BASE_URL_TMDB = "https://api.themoviedb.org/3/";

    /**
     * Método para pedir a la API las 10 películas más populares
     * @return Devuelve una lista de películas
     */
    public static List<MovieRecord> mostPopular(){
        //TODO Reemplazar el nombre, los espacios por +
        List<MovieRecord> movies = new ArrayList<>();
        try{
            String json = HttpUtil.get(BASE_URL_TMDB + "movie/popular?api_key="+ ConfigUtil.tmdbKEY()+"&language=es-ES", Map.of());
            MovieResponse respuesta = HttpUtil.MAPPER.readValue(json, MovieResponse.class);
            return respuesta.movies();
        }catch(Exception e ) {e.printStackTrace();}
        return new ArrayList<>();
    }

    /**
     * Método para pedir a la API la película con mayor votación por género
     * @return Devuelve un Map con el nombre del género como clave y la película como valor
     */
    public static Map<String, MovieRecord> topGeneros(){
        List<GeneroRecord> generos = listarGeneros();
        Map<String, MovieRecord> mejorPeliculaCategoria = new HashMap<>();
        for(GeneroRecord genero : generos){
            try{
                String json = HttpUtil.get(BASE_URL_TMDB+"discover/movie"+"?"+"api_key="+ConfigUtil.tmdbKEY()+"&"+"with_genres="+genero.id()+"&"+"sort_by=vote_average.desc"+"&"+"vote_count.gte=1000"+"&"+"language=es-ES",Map.of());
                MovieResponse responseMovie = HttpUtil.MAPPER.readValue(json, MovieResponse.class);
                mejorPeliculaCategoria.put(genero.genre(), responseMovie.movies().get(0));
            }catch(Exception e){ e.printStackTrace();}
        }
        return mejorPeliculaCategoria;
    }

    /**
     * Método para pedirle a la API la lista de los géneros
     * @return Devuelve una lista con los g´neros con id y nombre
     */
    private static List<GeneroRecord> listarGeneros(){
        GeneroResponse genero = null;
        try{
            String json = HttpUtil.get(BASE_URL_TMDB+"genre/movie/list"+"?"+"api_key="+ConfigUtil.tmdbKEY()+"&"+"language=es-ES",Map.of());
            genero = HttpUtil.MAPPER.readValue(json,GeneroResponse.class);
            return genero.generos();
        }catch(Exception e){
            e.printStackTrace();
        }
        return genero.generos() == null ? new ArrayList<>() : genero.generos();
    }
}
