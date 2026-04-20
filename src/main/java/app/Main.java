package app;

import model.JokeRecord;
import model.MovieRecord;
import service.JokeApiService;
import service.TMDBApiService;
import util.MostrarContenido;

import java.time.LocalDate;
import java.util.*;

/**
 * Clase app.Main
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 05/02/2026
 */
public class Main {
    private static Map<String, String> querys;
    private static  Scanner sc;
    public static void main(String[] args) throws Exception {
        sc = new Scanner(System.in);
        System.out.println("=== BIENVENID@ AL CAZADOR DE APIS ===\n\n");
        menu();
    }

    /**
     * Método del menú principal con dos opciones para cada API
     */
    private static void menu(){
       String opcion = "";
        while(!opcion.equals("0")){
            MostrarContenido.mostrarMenu();
            opcion = sc.nextLine();
            switch (opcion){
                case "1":
                    menuJokeApi();
                    break;
                case  "2":
                    menuTMDBApi();
                    break;
                case  "0":
                    break;
                default:
                    MostrarContenido.opcionValida();
            }
        }
    }

    /**
     * Menú para las opciones del JOKE API
     */
    private static void menuJokeApi(){
        querys = new HashMap<>();
        String opcion="";
        while(!opcion.equals("0")){
            MostrarContenido.menuJokeAPI();
            opcion = sc.nextLine();
            if(opcion.equals("1") || opcion.equals("2")){
                String tipo="";
                if(opcion.equals("2")) tipo = "twopart";
                else tipo = "single";
                querys.put("type",tipo);
                seleccionCategoriasJokeApi();
                seleccionarCantidadJoke();
                recuperarJokes();
            }
        }
    }

    /**
     * Método para seleccionar la categoria de del JOKE
     */
    private static void seleccionCategoriasJokeApi()  {
        List<String> categorias = List.of("Any","Misc","Programming","Dark","Pun","Spooky","Christmas");
        while(true){
            MostrarContenido.categoriasJokeApi();
            String opcion = sc.nextLine().trim();
            String categoria = "";
            if(opcion.length() != 1){
                MostrarContenido.opcionValida();
                continue;
            }
            if(opcion.equals("0"))break;
            try{
                if(Integer.valueOf(opcion) < 11 && Integer.valueOf(opcion) > 0){
                    categoria = categorias.get(Integer.parseInt(opcion)-1);
                    querys.put("category", categoria);
                    break;
                }else {
                    MostrarContenido.opcionValida();
                }
            }catch(NumberFormatException e){
                 e.printStackTrace();
                MostrarContenido.opcionValida();
            }
        }
    }

    /**
     * Método para seleccionar la cantidad de chistes entre 1 y 10
     */
    private static void seleccionarCantidadJoke(){
        MostrarContenido.mensajeGenerico("","\n¿Cuántos chistes quieres? La cantidad son de 1 a 10:");
        String opcion = sc.nextLine().trim();
        try{
            if(Integer.parseInt(opcion)<1) querys.put("amount","1");
            else if (Integer.parseInt(opcion)>10) querys.put("amount","10");
            else querys.put("amount",opcion);
        }catch(NumberFormatException e){
            e.printStackTrace();
            MostrarContenido.opcionValida();
        }
    }

    /**
     * Método para pedir a la api los jokes y mostrarlos por pantalla
     * @return
     */
    private static void recuperarJokes(){
        List<JokeRecord> jokes = JokeApiService.obtenerJokes(querys);
        if (jokes.isEmpty()) {
            MostrarContenido.genericoDatosVacios("chistes");
            return;
        }
        MostrarContenido.datosAPI(MostrarContenido.JOKE_API_NAME,"", querys);
        MostrarContenido.mensajeGenerico("1"," === 🤣 CHISTES SOBRE "+querys.get("category").toUpperCase()+" 🤣 ===");
        interaccionJoke(jokes);
    }

    /**
     * Método que maneja al interacción con los jokes y los muestras
     * @param jokes Recibe la lista con los jokes
     * @return Devuelve true SIEMPRE al terminar
     */
    private static void interaccionJoke(List<JokeRecord> jokes){
        for(JokeRecord j : jokes){
            if("twopart".equals(j.type())){
                MostrarContenido.mensajeGenerico("1","\""+j.pregunta()+"\"");
                try{
                    Thread.sleep(3000);
                }catch(InterruptedException e){e.printStackTrace();}
                MostrarContenido.mensajeGenerico("1","\""+j.respuesta()+"\"");
            }else
                MostrarContenido.mensajeGenerico("1","\""+j.joke()+"\"");
            try{
                Thread.sleep(3000);
                if(jokes.indexOf(j) + 1 == jokes.size()) return;
                MostrarContenido.mensajeGenerico("","\n¿😏Quieres más😏? (Pulsa enter para continuar, cualquier letra para salir)");
                String seguir = sc.nextLine().trim();
                if(!seguir.isBlank()){
                    return;
                }
            }catch(InterruptedException e){e.printStackTrace();}
        }
    }

    /**
     * Menú para la API de TMDB (The Movie Database)
     */
    private static void menuTMDBApi(){
        querys = new HashMap<>();
        String opcion="";
        while(!opcion.equals("0")){
            MostrarContenido.menuTMDBApi();
            opcion = sc.nextLine().trim();
            switch (opcion){
                case "1":
                    querys.put("language","es-ES");
                    querys.put("page","1");
                    mostPopular();
                    break;
                case "2":
                    querys.put("genre","*nombre de género*");
                    querys.put("sort_by","vote_average.desc");
                    querys.put("vote_count.get","1000");
                    querys.put("language","es-Es");
                    topGenero();
                    break;
                case "0" :
                    break;
                default:
                    MostrarContenido.opcionValida();
            }
        }
    }

    /**
     * Método para pedir a la API la lista con las películas más populares
     */
    private static void mostPopular(){
        List<MovieRecord> movies = TMDBApiService.mostPopular();
        if(movies.isEmpty()){
            MostrarContenido.genericoDatosVacios("películas");
            return;
        }
        MostrarContenido.datosAPI(MostrarContenido.TMDB_API_NAME,"/movie/popular", querys);
        MostrarContenido.popularTMDB(movies);
    }

    /**
     * Método para pedirle a la API la lista con las películas con mayour puntuación
     * de cada género
     */
    private static void topGenero(){
        Map<String, MovieRecord> topGeneros = TMDBApiService.topGeneros();
        if(topGeneros.isEmpty()){
            MostrarContenido.genericoDatosVacios("géneros y películas");
            return;
        }
        MostrarContenido.datosAPI(MostrarContenido.TMDB_API_NAME,"Obtener géneros: /genre/movie/list  ||  Obtener pelícua por género: /discover/movie ",querys);
        MostrarContenido.topGeneros(topGeneros);
    }
}
