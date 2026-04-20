package util;

import java.io.InputStream;
import java.util.Properties;

/**
 * Clase ConfigUtil
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 11/02/2026
 */
public class ConfigUtil {
    static final String TMDB_API_KEY;
    static{
       TMDB_API_KEY = cargarApi();
    }

    /**
     * Getter para la api key de la API TMDB
     * @return
     */
    public static String tmdbKEY(){
       return ConfigUtil.TMDB_API_KEY;
    }
    /**
     * Método para recuperar la clave de la API KEY
     * @return Devuelve la API KEY
     */
    private static String cargarApi(){
    Properties properties = new Properties();
    try(InputStream is = ConfigUtil.class.getClassLoader().getResourceAsStream("config.properties")){
       if(is == null){
           System.out.println("No se ha encontrado el fichero de config.");
           return null;
       }
       properties.load(is);
       return properties.getProperty("tmdb.api.key");
    }catch(Exception e){
       e.printStackTrace();
       return null;
    }
    }

}
