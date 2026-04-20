# 🕵🏻‍♀️CAZADORES DE APIS👩🏻‍💻
![Java](https://img.shields.io/badge/☕_Java-17+-blue)
![Maven](https://img.shields.io/badge/Maven-4.0-red?logo=apache-maven&logoColor=white)
![Jackson](https://img.shields.io/badge/Jackson-3.0.3-orange)
![License](https://img.shields.io/badge/License-GPLv3-green?)
![JOKEAPI](https://img.shields.io/badge/🤡_JOKE_API-v2-purple)
![TMDBAPI](https://img.shields.io/badge/🎬_TMDB-v3-cyan)

---

Cazadores de PIS es una aplicación por consola que se desarrolla en JAVA 17 como tarea académica. El objetivo de este proyecto es la demostración del aprendizaje de consumo y procesamiento de datos de dos APIs: una pública y otra mediante el uso de API KEY/TOKEN.

Se implementa como menú interactivo para mantener una estructura y dar facilidad a las consultas.


---

## Requisitos del Sistema
- ♨️ **Java**: 17 o superior
- 💻 **Sistema Operativo**: Windows/Linux/macOS
- 🛜 **Conexión a Internet**
---
## 📦 Dependencias necesarias para el proyecto

- **Jackson** `3.0.3` - Librería para la manipulación y el procesamiento de documentos JSON en JAVA

````xml

    <dependency>
        <groupId>tools.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>3.0.3</version>
        <scope>compile</scope>
    </dependency>

````

---

## 🏦 Estructura del proyecto 🏦
````
|
├── src/
|   └── main/
|       ├── java/
|       |    ├── app/
|       |    |    └── Main.java   # Entrada de la aplicación y Menú
|       |    ├── model/
|       |    |    ├── GeneroRecord.java       # Representación del genero 
|       |    |    ├── GeneroResponse.java     # Representación del JSON de genero
|       |    |    ├── JokeRecord.java         # Representación de los chistes
|       |    |    ├── MovieResponse.java      # Representacion de JSON de movie
|       |    |    └── MovieRecord.java        # Representación de movie
|       |    ├── service/
|       |    |    ├── JokeApiService.java     # 
|       |    |    └── TMDBApiService.java     # 
|       |    └── util/
|       |         ├── ConfigUtil.java         # Lectura del config.properties
|       |         ├── HttpUtil.java           # Conexión genérica para hacer peticiones a APIs
|       |         └── MostrarContenido.java   # Vista por consola
|       └── resource/     
|           └── config.properties     # Fichero de configuración
|             
├── pom.xml     # Dependencias del proyecto
|             
├── README.md   # Documentación de la aplicación           
|             

````
---
## ☑️Selección y Justificación de las APIs

###  v2 JOKE API : https://v2.jokeapi.dev/    🤡

**Función**

Proporciona chistes de diferentes temáticas

**URL Documentacion**

https://sv443.net/jokeapi/v2/

**Justificación**

Api sencilla para comenzar con el consumo de endpoints. No necesita autentificación.

### TMDB API : https://api.themoviedb.org/3/    🎬

**Función**

Base de datos extensa sobre películas y series.

**URL Documentacion**

https://developer.themoviedb.org/reference/intro/getting-started

**Justificación**

Api completa para profundizar en las consultas de los endpoints. Maneja muchos endpoints y params, permitiendo consultas complejas.

Necesita autentificación mediante una API KEY que se obtiene tras el registro gratuito. 
Esta API KEY se debe enviar como parámetro en el endpoint.

---

## Funcionalidades de la Aplicación

1.  **Menú Principal:** 
    *   JOKE API
    *   TMDB API
    *   SALIR
2.  **Menú JokeAPI:**
    *   Tipo de chiste: `single` o `twopart`
    *   Selecciona una categoría
    *   Indica la cantidad de chistes (1-10).
    *   **Salida Formateada:** La aplicación muestra los chistes uno por uno.
        *   Se implementa una pausa (`Thread.sleep`) entre la pregunta y la respuesta en los chistes de dos partes para dar tiempo a pensar la respuesta del chiste.
        *   Al terminar cada chiste, se pregunta si se desea continuar para ofrecer cierta interacción y dar la posibilidad de acabar antes
3.  **Menú TMDb:**
    *   **Top Películas Populares:** Muestra una tabla formateada con las 10 películas más populares del día, incluyendo su puesto, título, popularidad y puntuación. Se calcula la media general de puntuaciones
    *   **Mejor Película por Género :**
        *   La aplicación realiza una consulta para obtener la lista de géneto de las películas
        *   Por cada género, realiza otra consulta para obtener una lista ordenada por media de votor de películas
        *   **Salida Formateada:** Presenta una tabla donde cada fila muestra género, título de la película y puntuación media.
        * Se calcula la media general de puntuaciones
---

## Endpoints utilizados

### [JOKE API] Obtener chistes por categoría dada

**Método HTTP:** GET

**URL completa:** https://v2.jokeapi.dev/joke/{category}?type={type}&amount={amount}

**Parámetros:**

-category: String

-type: String : single o twoparts

-amount: int : del 1 al 10

**Ejemplo**
https://v2.jokeapi.dev/joke/programming?type=twoparts&amount=3

**RESPUESTA**
Devuelve un JSON con un array de objeto, en caso de ser amount = 1, devuelve un JSON de un solo objeto.

📜ESTRUCTURA JSON 📜
````json

{       // Estructura general del JSON con lista
    "error": boolean,
    "amount": int,
    "jokes": [         
        {        // Estructura general del objeto devuelto (Joke)
            "category": String,     // Campo recogido
            "type": String,     // Campo recogido    
            "setup": String,    // Campo recogido    **
            "delivery": String, // Campo recogido    **
            "joke": String      // Campo recogido    **
            "flags": {
                "nsfw": boolean,
                "religious": boolean,
                "political": boolean,
                "racist": boolean,
                "sexist": boolean,
                "explicit": boolean
            },
````
````

** Estos campos aparecen según el tipo de joke: 

type: single --> campo joke
type: twoparts --> campos setup y delivery

````

**CÓDIGO DE RESPUESTA:** 200 OK

**Parseo en Java:** Se opta por utilizar directamente JsonNode a modo de práctica con dicha estructura, siendo consciente de que su uso se enfoca frente a estructuras de datos más complejas o desconocimieto de estos.


### [TMDB API] TOP 10 Películas más populares

**Método HTTP:** GET

**URL completa:** https://api.themoviedb.org/3/movie/popular?api_key={API_KEY}&language={codigo_language}}

**Parámetros:**

-api_key = String

-language = String


**Ejemplo**
https://api.themoviedb.org/3/movie/popular?api_key={API_KEY}&language=es-ES

**RESPUESTA**
Devuelve un JSON con un array de objeto, en caso de ser amount = 1, devuelve un JSON de un solo objeto.

📜ESTRUCTURA JSON 📜
````json

{       // Estructura general del JSON con lista de películas
    "page": int,
    "results": [         // Estructura general del objeto devuelto (Movie)
        {                           
            "adult": boolean,
            "backfrop_path": String,    
            "genre_ids": int[],
            "id": int,
            "original_language": String,
            "original_title": String,
            "overview": String,     // Campo recogido
            "popularity": double,   // Campo recogido
            "poster_path": String,
            "release_date": String, // Campo recogido
            "title": String,    // Campo recogido
            "video": boolean,
            "vote_averge": double,  // Campo recogido
            "vote_count": double    // Campo recogido
        },
        
````

**CÓDIGO DE RESPUESTA:** 200 OK

**Parseo en Java:** -Mapeo mediante ObjectMapper a MovieResponse -> MovieRecord

### [TMDB API] Obtener la película con mejor puntuación de cada género

**Método HTTP:** GET

**URLs completas:** 

-Lista de Géneros: https://api.themoviedb.org/3/genre/movies/list?api_key={API_KEY}&language={language}}
-Lista de películas de X género ordenado en orden descendente que tengan más de 1000 votos: https://api.themoviedb.org/3/discover/movie?api_key={API_KEY}&with_genres={id_genero}&sort_by={PARAMETRO_ORDEN}&vote_count.gte={NÚMERO_VOTOS}&language={language}

**Parámetros:**

-api_key = String

-language = String

-with_genres = int

-sort_by = String

-vote_count.gte = int



**Ejemplo**
https://api.themoviedb.org/3/genre/movies/list?api_key={API_KEY}&language=es-ES

https://api.themoviedb.org/3/discover/movie?api_key={API_KEY}&with_genres=28&sort_by=vote_average.desc&vote_count.gte=1000&language=es-ES


**RESPUESTA**

LISTA DE GÉNEROS

📜ESTRUCTURA JSON 📜

````json
{
  // Estructura general del JSON con lista de géneros

  "genres": [
    {
      // Estructura general del objeto devuelto (Genero)
      "id": int,
      "name": String
    }
  ]
}


````

LISTA DE PELÍCULAS CON MEJOR PUNTUACIÓN ORDENADOS DE MANERA DESCENDENTE POR LA PUNTUACIÓN CON IGUAL O MÁS DE 1000 VOTOS DE UN GÉNERO DADO

📜ESTRUCTURA JSON 📜

````json

{       // Estructura general del JSON con lista de películas
    "page": int,
    "results": [         // Estructura general del objeto devuelto (Movie)
        {                           
            "adult": boolean,
            "backfrop_path": String,    
            "genre_ids": int[],
            "id": int,
            "original_language": String,
            "original_title": String,
            "overview": String,     // Campo recogido
            "popularity": double,   // Campo recogido
            "poster_path": String,
            "release_date": String, // Campo recogido
            "title": String,    // Campo recogido
            "video": boolean,
            "vote_averge": double,  // Campo recogido
            "vote_count": double    // Campo recogido
        },

````

**CÓDIGO DE RESPUESTA:** 200 OK, 401 UNAUTHORIZED

**Parseo en Java:**

-Mapedio mediante ObjectMapper a GeneroResponse -> GeneroRecord

-Mapeo mediante ObjectMapper a MovieResponse -> MovieRecord

## MANEJO DE CÓDIGOS DE ERROR



---
## 👨‍💻 Autor

**Sandra María Moñino García**
- Email: smmoninog01@iesalbarregas.es
- Licencia: GPL v3
- Fecha: 12 de febrero de 2026

---
## 📄 Licencia

Este proyecto está bajo la Licencia GPL v3. Ver archivo `LICENSE` para más detalles.



