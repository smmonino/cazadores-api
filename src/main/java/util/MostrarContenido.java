package util;

import model.MovieRecord;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Clase MostrarContenido
 * Clase que se encarga de la vista de la aplicación, mmuestra todo por pantalla
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 10/02/2026
 */
public class MostrarContenido {
    public static final String TMDB_API_NAME = "The Movie Database API";
    public static final String JOKE_API_NAME= "JOKE API";

    /**
     * Método para msotrar por pantalla el menú principal con sus opciones
     */
    public static void mostrarMenu(){
        System.out.println("\t1. 🤡"+JOKE_API_NAME+"🤡");
        System.out.println("\t2. 🎬"+TMDB_API_NAME+"🎬");
        System.out.println("\t0. ⬅️Salir\n");
        System.out.print("Elige tu opción: ");
    }

    /**
     * Método para mostrar por pantalla que no es una opción válida del menú
     * Recuerda la opción para salir del menú
     */
    public static void opcionValida(){
        System.out.println("Introduce una opción válida. Recuerda que para salir debes introducir 0.");
    }

    /**
     * Método para msotrar por pantalla el menú de la API JOKE con sus opciones
     */
    public static void menuJokeAPI(){
        System.out.println("\n\n === ¿QUIERES UNAS BUENAS RISAS? ? ===");
        System.out.print("\nElige entre dos versiones de chistes: \n\t1. Una parte\n\t2. Dos partes(Tendrás interacción para adivinar el final del chiste 😉)\n\t0. ⬅️Volver atrás\nTipo: ");
    }

    /**
     * Método para msotrar por pantalla el menú de categorías para la API JOKE con sus opciones
     */
    public static void categoriasJokeApi(){
        System.out.println(" === LISTA DE CATEGORÍAS ===\n");
        System.out.println("\t1. 🔀Aleatoria");
        System.out.println("\t2. 👽Miscelánea (Sin categoría)");
        System.out.println("\t3. 💻Programación");
        System.out.println("\t4. 🧔🏿Dark");
        System.out.println("\t5. 🤡Pun");
        System.out.println("\t6. 👹Terror");
        System.out.println("\t7. 🎅🏻Navideño");
        System.out.println("\t0. ⬅️Volver atrás\n");
        System.out.print("\nOpción: ");
    }

    /**
     * Método para mostrar por pantala que no se encuentra X contenido
     * @param contenido El contenido que no se ha encontrado
     */
    public static void genericoDatosVacios(String contenido){
        System.out.println("No se han encontrado "+contenido+" 😿");
    }
    /**
     * Método para msotrar por pantalla el menú de la API TMDB con sus opciones
     */
    public static void menuTMDBApi(){
        System.out.println("\n\n === 🎬 DE QUÉ QUIERES SABER CINÉFILX 🎬 ===");
        System.out.print("\n¿Qué te apetece consultar? \n\t1. TOP 10 Películas más populares del "
                + LocalDate.now()+
                "\n\t2. TOP película por género \n\t0. ⬅️Volver atrás\nOpción: ");
    }

    /**
     * Método para mostrar por pantalla un texto con salto de linea o sin el
     * @param opcion La opción para el syso
     * @param texto El teto para mostrar
     */
    public static void mensajeGenerico(String opcion, String texto){
        if(opcion.equals("1")) System.out.println(texto);
        else System.out.print(texto);
    }

    /**
     * Método para msotrar por pantalla una tabla con formato para las peliculas más populares según sus votos
     * Además mjestra una media de las puntuaciones
     * @param movies Recibe la lsita de películas
     */
    public static void popularTMDB(List<MovieRecord> movies){
        double puntuacionTotal = 0;
        final int TOTALES = 10;
        System.out.println("TOP 10 PELÍCULAS MÁS POPULARES DEL"+LocalDate.now()+"\n"
        +"-".repeat(105) + "\n"
        +String.format(
                "%-8s | %-50s | %-11s | %-10s",
                "PUESTO","TÍTULO","POPULARIDAD","PUNTUACIÓN")+"\n"
       // +"PUESTO"+"|"+"TÍTULO"+"|"+"POPULARIDAD"+"|"+"PUNTUACIÓN"+"\n"
        +"-".repeat(105));
       for(int i = 0 ; i < 10; i++){
           System.out.println(String.format("%-8d | %-50s | %-11.2f | %-10.1f",
                   i+1,
                   movies.get(i).title(),
                   movies.get(i).popularity(),
                   movies.get(i).voteAverage())
           );
            puntuacionTotal += movies.get(0).voteAverage();
       }
       System.out.println("-".repeat(105));
       System.out.println("MÉTRICA >>> La puntuación media del TOP 10 Películas más populares es : "
               +String.format("%-2.2f",puntuacionTotal/TOTALES)+"/10"+"\n"
       +"=".repeat(105)+"\n");
    }

    /**
     * Método para mostrar como cabecera los datos de la API
     * @param nombreApi Recibe el nombre de la API
     * @param endpoint Recibe el endpoint utilizao
     * @param querys Recibe las querys utilizadas
     */
    public static void datosAPI(String nombreApi, String endpoint, Map<String,String> querys){
        String parametros="";
        for(Map.Entry<String, String> query : querys.entrySet()){
            parametros+=query.getKey()+"="+query.getValue()+",";
        }
        System.out.println("=".repeat(105)+"\n"
        +"API: "+nombreApi+"\n"
        +"ENDPOINT: "+endpoint+"\n"
        +"PARAMETROS: "+parametros.substring(0,parametros.length()-1)+"\n"
        +"=".repeat(105));
    }

    /**
     * Método para mostrar por pantalla una tabla formateada para la mejor película por género y sus puntuación
     * Muestra además una media de las puntuaciones
     * @param movies Recibe el Map con los nombres de los g´neros y las películas
     */
    public static void topGeneros(Map<String, MovieRecord> movies){
        double totalPuntuacion = 0;
        System.out.println("MEJOR PELÍCULA POR GÉNERO "+"\n"
                +"-".repeat(105) + "\n"
                +String.format(
                "%-20s | %-65s | %-12s",
                "GÉNERO","TÍTULO","PUNTUACIÓN")+"\n"
                // +"PUESTO"+"|"+"TÍTULO"+"|"+"POPULARIDAD"+"|"+"PUNTUACIÓN"+"\n"
                +"-".repeat(105));
        for(Map.Entry<String, MovieRecord> movie : movies.entrySet()){
            totalPuntuacion += movie.getValue().voteAverage();
            System.out.println(String.format("%-20s | %-65s | %-10.1f",
                    movie.getKey(),
                    movie.getValue().title(),
                    movie.getValue().voteAverage())
            );
        }
        System.out.println("-".repeat(105));
        System.out.println("MÉTRICA >>> La puntuación media del TOP 10 Películas más populares es : "
                +String.format("%-2.2f",totalPuntuacion/movies.size())+"/10"+"\n"
                +"=".repeat(105)+"\n");
    }

    /**
     * Método para controla el código de error obtenido
     * Muestra un mensaje con el código de error y su significado
     * @param codigo
     */
    public static void mostrarMensajeError(int codigo){
        switch (codigo){
            case 400:
                System.out.println("❌ERROR 400: Hay un problema con la solicitud.");
                break;
            case 401:
                System.out.println("❌ERROR 401: Se necesia autenticación.");
                break;
            case 403:
                System.out.println("❌ERROR 403: No hay permisos para acceder.");
                break;
            case 404:
                System.out.println("❌ERROR 404: No se ha encontrado.");
                break;
            case 500:
                System.out.println("❌ERROR 500: Error interno del servidor.");
                break;
            case 503:
                System.out.println("❌ERROR 503: Servicio no disponible temporalmente.");
                break;
        }
    }
}
