package util;

import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

/**
 * Clase HttpUtil
 * Programa
 *
 * @author Sandra María Moñino García, smmoninog01@iesalbarregas.es
 * @license GPL v3
 * @date 05/02/2026
 */
public class HttpUtil {
    public static final ObjectMapper MAPPER = new ObjectMapper();
    //
    //Instanciamos el cliente y le damos el tiempo de espera máximo para la conexión
    public static final HttpClient CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15)).build();

    /**
     * Método para hacer una petición de tipo GET a una API
     * @param url Recibe la url
     * @param headers Recibe la cabecera
     * @return Devuelve el cuerpo de la respuesta
     * @throws Exception Maneja las excepciones
     */
    public static String get(String url, Map<String, String> headers) throws Exception{
        HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(20)).GET();
        if(headers != null ) headers.forEach(builder::header);
        HttpResponse<String> response = CLIENT.send(builder.build(), HttpResponse.BodyHandlers.ofString());
        int codigoRespuesta = response.statusCode();
        if(codigoRespuesta <200 || codigoRespuesta >= 300){
            MostrarContenido.mostrarMensajeError(codigoRespuesta);
            MostrarContenido.mensajeGenerico("1",response.body());
        }
        return response.body();
    }
}
