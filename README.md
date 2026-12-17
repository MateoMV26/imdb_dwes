# imdb_dwes

Aplicación Spring Boot sobre la base de datos `imdb_dwes` (películas, actores, directores, géneros, usuarios, comentarios y listas). Proyecto del módulo Desarrollo Web en Entorno Servidor (2.º DAW, curso 2026-27).

Estado actual: **Entrega 2 (UT3 y UT4)**, etiqueta `entrega-ut3`. Páginas públicas de consulta (solo GET) con servicios, controladores y vistas Thymeleaf, sobre el modelo común.

## Modelo de clases

```mermaid
classDiagram
    class Movie {
        Integer id
        String name
        Integer year
        Float rating
        String posterUrl
    }
    class Director {
        Integer id
        String firstName
        String lastName
    }
    class Genre {
        Integer id
        String name
    }
    class Actor {
        Integer id
        String firstName
        String lastName
        Gender gender
    }
    class Role {
        Integer id
        String characterName
    }
    class Gender {
        <<enumeration>>
        M
        F
    }
    class User {
        Long id
        String username
        String email
        String password
        UserRole userRole
        boolean active
        LocalDateTime createdAt
    }
    class UserRole {
        <<enumeration>>
        USER
        ADMIN
    }
    class Comment {
        Long id
        String text
        LocalDateTime createdAt
        LocalDateTime updatedAt
    }
    class MovieList {
        Long id
        String name
        String description
        LocalDateTime createdAt
    }

    Movie "1..*" -- "1..*" Director : dirigida por
    Movie "*" -- "1..*" Genre : clasificada en
    Actor "1" -- "*" Role : interpreta
    Movie "1" -- "*" Role : reparto
    Actor --> Gender
    User --> UserRole
    User "1" -- "*" Comment : escribe
    Movie "1" -- "*" Comment : recibe
    User "1" -- "*" MovieList : crea
    MovieList "*" --> "*" Movie : contiene
```

## Arquitectura

Paquete base `com.mateomv66.imdb`: `model` (entidades y enums), `repository`, `dto` (records), `service` (interfaces, implementaciones y `NoEncontradoException`) y `controller` (controladores y `ManejadorErrores`).

Navegador → controlador → servicio → repositorio → MariaDB. El controlador solo conoce servicios; el servicio lee las entidades dentro de `@Transactional(readOnly = true)` y devuelve DTO; la plantilla solo ve DTO.

## Cómo arrancar

### Requisitos

- Java 21 o superior.
- XAMPP con MariaDB y phpMyAdmin.
- IntelliJ IDEA (o terminal con el wrapper `mvnw`).

### Pasos

1. Arranca MariaDB desde XAMPP (puerto 3306).
2. En phpMyAdmin, **Importar** `imdb_dwes_entidades.sql` (borra y crea de nuevo la base de datos `imdb_dwes`).
3. Arranca la aplicación **una vez** (`ImdbDwesApplication`). Hibernate crea `users`, `comments`, `movie_lists` y `movie_lists_movies`, y Spring carga `imdb_dwes_relaciones.sql` (está en `src/main/resources`, no se toca).
4. **Después** del primer arranque, importa `imdb_dwes_pruebas.sql` en phpMyAdmin (usuarios, comentarios y listas de prueba). No está en `resources`. Se puede repetir sin duplicar datos (usa `INSERT IGNORE`).
5. Abre `http://localhost:8080/`.

Si tu MariaDB tiene otro usuario, contraseña o puerto, cambia las tres primeras líneas de `application.properties`.

## Qué hace

### Entrega 1 · Modelo de clases con JPA

Ocho entidades y dos enums mapeados con JPA (ver diagrama). En la Entrega 2 se sustituyen por el modelo común, sin cambiar el mapeo, y se retira la clase de consola.

### Entrega 2 · UT3 y UT4

| Ruta | Vista | Qué muestra |
|---|---|---|
| `GET /` (y `/index`) | `index` | Las 10 películas mejor valoradas (nota descendente, desempate por título); sin nota excluidas |
| `GET /movies/{id}` | `movies/detail` | Ficha: año, nota (o «Sin nota»), póster, géneros, directores, reparto por apellido y comentarios del más reciente al más antiguo |
| `GET /actors/{id}` | `actors/detail` | Filmografía ordenada por año, con el personaje |
| `GET /directors/{id}` | `directors/detail` | Películas ordenadas por año |
| `GET /lists/{id}` | `lists/detail` | Lista con propietario, descripción y películas por título |

Errores: un id inexistente da **404** (`error/404`), un id que no es un número da **400** (`error/400`), una ruta inventada da 404 y un fallo interno 500 (`error/500`). Las páginas de error no muestran detalles técnicos.

## Cómo se prueba

No se ha podido automatizar contra MariaDB; se comprueba en el navegador con F12 › Red. La columna *Resultado* se rellena al ejecutar cada prueba.

| Dirección | Código | Qué debe verse | Resultado |
|---|---|---|---|
| `/` | 200 | 10 películas de *Godfather, The* (9.0) a *Garden State* (8.3); sin *Reservoir Dogs* ni películas sin nota; cada una enlaza a su ficha | |
| `/movies/207992` | 200 | *Matrix, The*, 1999, 8.5; Action/Sci-Fi/Thriller; Andy & Larry Wachowski enlazados; 36 papeles (Keanu Reeves / Neo…); 3 comentarios: luis (editado), «Usuario dado de baja», ana (con `<b>Imprescindible</b>` visible como texto) | |
| `/movies/30959` | 200 | *Batman Begins*, 2005, «Sin nota» y sin comentarios | |
| `/actors/22591` | 200 | Kevin Bacon: 9 películas, de *Animal House* (1978, Chip Diller) a *Mystic River* (2003, Sean Devine) | |
| `/directors/78273` | 200 | Tarantino: *Reservoir Dogs* (1992), *Pulp Fiction* (1994), *Kill Bill 1* (2003), *Kill Bill 2* (2004) | |
| `/lists/1` | 200 | «Ciencia ficción» de ana, con descripción y 6 películas por título (de *Aliens* a *Vanilla Sky*) | |
| `/movies/9999`, `/actors/9999`, `/lists/999`, `/no/existe` | 404 | Página de error propia con cabecera y pie | |
| `/movies/abc` | 400 | Página de error 400 propia | |

Los pósters de *Braveheart* y *JFK* no cargan: la URL de los datos no responde.

## Decisiones y limitaciones

### Decisiones de la Entrega 2

1. **`GET /movies/9999` de principio a fin.** `DispatcherServlet` lo dirige a `MovieController.detail` (`@GetMapping("/{id}")`), que llama a `MovieServiceImpl.buscarPorId`. Esta llama a `movieRepository.findById(9999)`; el resultado viene vacío y el servicio lanza `NoEncontradoException("No existe la película 9999")`. El controlador no la captura: la recoge `ManejadorErrores.noEncontrado` (`@ControllerAdvice`), que pone el mensaje en el modelo y devuelve `error/404` con `@ResponseStatus(NOT_FOUND)`. Quien decide que es un 404 es la capa web (`ManejadorErrores`); el servicio solo dice «no existe».
2. **DTO y no entidades.** El controlador y la plantilla trabajan con records para no depender de JPA ni de relaciones LAZY, y para no exponer más datos de los necesarios (por ejemplo, la contraseña de `User`). Si se pusiera una `Movie` en el modelo con `open-in-view=false`, la sesión de Hibernate ya estaría cerrada al pintar la plantilla y recorrer `cast` o `comments` daría `LazyInitializationException` (500).
3. **Dónde se leen reparto y comentarios.** En `MovieServiceImpl.buscarPorId`, dentro de `@Transactional(readOnly = true)`: el reparto con `RoleRepository.findCastByMovie` y los comentarios con `CommentRepository.findByMovieNewestFirst` (ambas con `join fetch`). Al devolver el DTO ya está todo copiado en listas normales, por eso no hay `LazyInitializationException`.
4. **Interfaz + implementación y repositorios por constructor.** El controlador depende de la interfaz (`MovieService`): se puede cambiar la implementación sin tocarlo, y es más fácil de probar con un servicio falso. Los repositorios llegan por constructor con campos `final`: Spring los inyecta al crear el bean, no pueden quedar sin asignar y no hace falta `@Autowired`.
5. **El comentario con `<b>`.** Se muestra literalmente como texto (`<b>Imprescindible</b>`) porque `th:text` escapa los caracteres especiales (`&lt;b&gt;`). Con `th:utext` el navegador lo interpretaría como etiqueta y saldría en negrita; peor, cualquier usuario podría guardar un `<script>` que se ejecutaría en el navegador de quien viera el comentario (XSS almacenado).
6. **Fragmentos.** `fragmentos.html` tiene `cabeza(titulo)` (único con parámetro: el título de la pestaña), `cabecera` (nombre y navegación) y `pie`. Para añadir un enlace «Mis listas» al menú solo habría que cambiar `fragmentos.html` (el fragmento `cabecera`), y si hiciera falta crear su ruta, controlador y plantilla; el resto de plantillas no se tocan.

### Otras decisiones

- Orden y filtros en las consultas de los repositorios, no en Java.
- Comentarios de usuarios inactivos: se muestra «Usuario dado de baja».
- Los DTO son `record`; los servicios lanzan `NoEncontradoException` (en el paquete `service`).
- `spring.jpa.open-in-view=false` y `spring.thymeleaf.cache=false` (desarrollo).

### Limitaciones

- Solo consulta (GET): no hay alta, edición, login ni búsqueda.
- La prueba automática `contextLoads` necesita MariaDB arrancada.
- Los pósters con URL rota no se muestran.

## Uso de IA

- Apoyo para entender el enunciado, las prácticas guiadas y la estructura por capas.
