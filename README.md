# README

# imdb_dwes

Aplicación Spring Boot sobre la base de datos `imdb_dwes` (películas, actores, directores, géneros, usuarios, comentarios y listas). Proyecto del módulo Desarrollo Web en Entorno Servidor (2.º DAW, curso 2026-27).

Estado actual: **Entrega 1 (UT2)**. El modelo de clases está mapeado con JPA y una clase de consola lanza diez comprobaciones sobre él.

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

## Cómo arrancar

### Requisitos

- Java 21 o superior.
- XAMPP con MariaDB (10.3 o superior) y phpMyAdmin.
- IntelliJ IDEA (o cualquier terminal: el proyecto incluye el wrapper de Maven, `mvnw`).

### Pasos

1. **Arranca MariaDB** desde el panel de control de XAMPP (botón *Start* de MySQL). Debe escuchar en el puerto 3306.
2. **Crea la base de datos.** En phpMyAdmin (`http://localhost/phpmyadmin`), pestaña **Importar**, selecciona el fichero `imdb_dwes_entidades.sql` y pulsa *Importar*. El script borra la base de datos `imdb_dwes` si existe y la crea de nuevo con las tablas `actors`, `directors`, `genres` y `movies`. Se puede volver a ejecutar siempre que se quiera empezar de cero.
3. **No ejecutes `imdb_dwes_relaciones.sql`.** Ya está en `src/main/resources/` y lo ejecuta Spring al arrancar.
4. **Revisa `src/main/resources/application.properties`.** Con una instalación estándar de XAMPP no hay que cambiar nada. Si tu MariaDB tiene otro usuario, contraseña o puerto, modifica estas líneas:
    
    ```
    spring.datasource.url=jdbc:mariadb://localhost:3306/imdb_dwes
    spring.datasource.username=root
    spring.datasource.password=
    ```
    
    Las demás propiedades hacen que Hibernate cree las tablas que faltan (`ddl-auto=update`) y que, después, Spring cargue las relaciones (`spring.sql.init.*` y `defer-datasource-initialization=true`).
    
5. **Ejecuta la aplicación:** en IntelliJ, el triángulo verde de `ImdbDwesApplication`, o desde la raíz del proyecto:
    
    ```bash
    ./mvnw spring-boot:run        # en Windows: mvnw.cmd spring-boot:run
    ```
    

### Qué debe verse al arrancar

- No hay errores y la aplicación termina sola (no hay servidor web).
- En la consola aparecen las diez comprobaciones, cada una con un título como `== 3 · Filmografía de Kevin Bacon ==`.
- En phpMyAdmin, la base de datos `imdb_dwes` tiene ahora también las tablas `movies_directors`, `movies_genres`, `roles`, `users`, `comments`, `movie_lists` y `movie_lists_movies`.

## Qué hace

### Entrega 1 · Modelo de clases con JPA

- Una entidad JPA por cada clase del modelo (paquete `Modelo`), con sus relaciones mapeadas y las restricciones del modelo (valores únicos, longitudes y campos obligatorios).
- Un repositorio de Spring Data JPA por entidad (paquete `Repositorio`), con las consultas como métodos del repositorio (derivadas por el nombre del método o con `@Query`).
- `ComprobacionConsola` (paquete `App`), que se ejecuta sola al arrancar y lanza diez comprobaciones sobre el modelo.

Las diez comprobaciones y su resultado esperado:

| N.º | Comprobación | Resultado esperado |
| --- | --- | --- |
| 1 | Ficha de la película 207992 | *Matrix, The*, 1999, 8.5; Action, Sci-Fi y Thriller; Andy Wachowski y Larry Wachowski |
| 2 | Reparto de esa película, ordenado por apellido | 36 papeles (Keanu Reeves como Neo, etc.) |
| 3 | Filmografía de Kevin Bacon, ordenada por año | 9 películas, de *Animal House* (1978) a *Mystic River* (2003) |
| 4 | Películas de Quentin Tarantino, ordenadas por año | 4 películas, de *Reservoir Dogs* (1992) a *Kill Bill: Vol. 2* (2004) |
| 5 | Películas de Sci-Fi, de mayor a menor nota | 6 películas, de *Star Wars* (8.8) a *Hollow Man* (5.3) |
| 6 | Las 10 películas con mejor nota (desempate por título) | De *Godfather, The* (9.0) a *Garden State* (8.3) |
| 7 | Películas sin nota | *Batman Begins* y *Pirates of the Caribbean* |
| 8 | Películas con «the» en el título | 6 películas |
| 9 | Crear, si no existen, el usuario `prueba`, su comentario y su lista «Ciencia ficción» | La lista tiene 6 películas y la película 207992 tiene 1 comentario; al volver a arrancar no se crea nada |
| 10 | Crear una película de prueba con su director, género, papel, comentario y lista; después, borrarla | Antes: 10 películas de Kevin Bacon y 7 en la lista. Después: 9 y 6, sin papel ni comentario de prueba |

## Cómo se prueba

En esta entrega no hay pruebas automáticas: **la consola es la batería de pruebas**. Cada comprobación tiene un resultado esperado conocido (tabla anterior).

1. Importa `imdb_dwes_entidades.sql` en phpMyAdmin para partir de una base de datos limpia.
2. Arranca la aplicación (`ImdbDwesApplication`). La consola ejecuta las diez comprobaciones.
3. Compara la salida con la tabla anterior. La salida completa de una ejecución está guardada en [`salida-consola.txt`](salida-consola.txt), en la raíz del repositorio.
4. En phpMyAdmin, comprueba que las tablas intermedias tienen estas filas (si se para y se vuelve a arrancar, las cifras no cambian):
    
    
    | Tabla | Filas |
    | --- | --- |
    | `movies_directors` | 41 |
    | `movies_genres` | 103 |
    | `roles` | 1.989 |
5. Comprueba también que `actors`, `directors`, `genres` y `movies` no tienen columnas que no estén en el contrato (un nombre de columna mal escrito no da error: Hibernate añadiría una columna nueva).

## Decisiones y limitaciones

### Decisiones de mapeo

**1. En cada relación muchos a muchos, ¿qué lado es el propietario y por qué?**

- `Movie`–`Director` y `Movie`–`Genre`: el propietario es `Movie`. Tiene los `@ManyToMany` con `@JoinTable` (`movies_directors` y `movies_genres`) y es la única clase que conoce la relación; `Director` y `Genre` no tienen colección de películas. Lo elegí así porque la película es el centro del modelo y el contrato pide esas tablas con `movie_id` y el id del otro lado. Las películas de un director se consultan con `MovieRepository.buscarPorDirector`.
- `MovieList`–`Movie`: el propietario es `MovieList`, que declara `@JoinTable(name = "movie_lists_movies")` con `list_id` y `movie_id`. La relación es unidireccional, como indica el diagrama.

**2. ¿Por qué `Role` es una clase y no una relación muchos a muchos entre `Actor` y `Movie`?**

Porque la relación tiene un dato propio: el nombre del personaje (`characterName`, columna `role`). Un `@ManyToMany` solo guarda las dos claves ajenas y no puede llevar atributos. Por eso `Role` es una entidad con su propio `id` y dos `@ManyToOne` (`actor` y `movie`). Además lleva la restricción `@UniqueConstraint({"actor_id", "movie_id", "role"})`: el mismo actor no puede tener el mismo papel dos veces en la misma película. El nombre del papel es obligatorio (`nullable = false`), pero se admite vacío, porque hay 19 papeles con el nombre vacío.

**3. ¿Por qué `MovieList` conoce sus películas, pero una película no sabe en qué listas está? ¿Qué ganaría y qué perdería si fuera bidireccional?**

Una lista necesita sus películas para mostrarlas, pero una película no necesita saber en qué listas aparece, y el diagrama la deja unidireccional. Si fuera bidireccional ganaría poder escribir `pelicula.getLists()` y, por ejemplo, en la comprobación 10 no necesitaría `findByMoviesId` para localizar las listas antes de borrar la película. Perdería sencillez: habría que mantener sincronizados los dos lados, `Movie` tendría una colección LAZY más y habría que evitar bucles en `toString`. Para lo que hace esta entrega no compensa.

**4. ¿Qué cascadas has puesto y por qué? ¿Qué ocurre en la comprobación 10 si las quitas?**

En `Movie`, `roles` y `comments` llevan `cascade = CascadeType.ALL` y `orphanRemoval = true`: un papel o un comentario no tienen sentido sin su película, y el enunciado pide que borrar una película borre su reparto y sus comentarios. No hay cascada en los `@ManyToMany` (`directors`, `genres`, `MovieList.movies`): directores, géneros y películas se comparten con otras entidades y no deben borrarse en cadena. Si quito las cascadas, el `delete` de la película en la comprobación 10 falla con `Cannot delete or update a parent row: a foreign key constraint fails`, porque `roles` y `comments` siguen apuntando a ella. La tabla `movie_lists_movies` no la limpia ninguna cascada (el propietario es `MovieList`), por eso en la consola quito la película de sus listas antes de borrarla. Además, como creo el papel y el comentario en la misma transacción, los añado también a `pelicula.getRoles()` y `pelicula.getComments()`, para que la cascada los vea.

**5. ¿Cómo has evitado `LazyInitializationException` en la clase de consola?**

Con `@Transactional` en el método `run()` de `ComprobacionConsola`. Spring lo llama a través de un proxy, así que abre una transacción y la sesión de Hibernate permanece abierta durante toda la consola. Las colecciones LAZY (`genres` y `directors` en la comprobación 1, `MovieList.movies` en la 10) se cargan cuando se recorren. Sin la anotación, cada llamada al repositorio abriría y cerraría su propia sesión y recorrer una colección fallaría. Es una sola transacción para todo, así que si una comprobación lanza una excepción, se deshace todo lo hecho.

**6. ¿Por qué los `id` de `Movie`, `Director`, `Actor` y `Genre` son `Integer`, y los de `User`, `Comment` y `MovieList` pueden ser `Long`?**

Las tablas `movies`, `directors`, `actors` y `genres` ya existen, creadas por el script `imdb_dwes_entidades.sql`, y sus columnas `id` son `int`. Las tablas intermedias y `roles` las crea Hibernate con claves ajenas hacia ellas, y la columna que crea toma el tipo del `id` de la entidad: con `Long` sería `bigint`, MariaDB rechazaría la clave ajena (`int` frente a `bigint`) y la aplicación arrancaría sin integridad referencial. `users`, `comments` y `movie_lists` no existen de antemano: las crea Hibernate a partir de mis entidades, y todas las columnas que apuntan a ellas se crean con el mismo tipo, así que `Long` (`bigint`) es coherente.

### Otras decisiones

- `rating` es `Float` (envoltorio), no `float`, porque dos películas no tienen nota y la columna admite nulos.
- Las claves se generan con `GenerationType.IDENTITY`, porque las tablas usan `AUTO_INCREMENT`.
- Las colecciones son `Set`, para que Hibernate cree las tablas intermedias con clave primaria compuesta. El script de relaciones se ejecuta en cada arranque y depende de ella para no duplicar filas.
- Los enumerados (`Gender` y `UserRole`) se guardan por su nombre (`EnumType.STRING`).

### Limitaciones

- No hay pruebas automáticas: llegan en la entrega 2. La consola es la única comprobación.
- El usuario y la contraseña de MariaDB están escritos en `application.properties`. Son los de la base de datos local de prácticas; pasarán a variables de entorno en la entrega 4.
- La contraseña del usuario de prueba (`prueba`) se guarda en texto plano, porque en esta entrega no hay autenticación.
- Toda la consola va en una única transacción (decisión de la pregunta 5): un fallo en una comprobación deshace también lo anterior.

## Uso de IA

- Resolver dudas sobre el tipo de cada relación JPA, las cascadas y los errores de compilación y de arranque.
- Redactar el borrador de este README.