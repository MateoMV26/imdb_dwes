package com.mateomv66.App;

import com.mateomv66.Modelo.Actor;
import com.mateomv66.Modelo.Comment;
import com.mateomv66.Modelo.Director;
import com.mateomv66.Modelo.Genre;
import com.mateomv66.Modelo.Movie;
import com.mateomv66.Modelo.MovieList;
import com.mateomv66.Modelo.Role;
import com.mateomv66.Modelo.User;
import com.mateomv66.Modelo.UserRole;
import com.mateomv66.Repositorio.ActorRepository;
import com.mateomv66.Repositorio.CommentRepository;
import com.mateomv66.Repositorio.DirectorRepository;
import com.mateomv66.Repositorio.GenreRepository;
import com.mateomv66.Repositorio.MovieListRepository;
import com.mateomv66.Repositorio.MovieRepository;
import com.mateomv66.Repositorio.RoleRepository;
import com.mateomv66.Repositorio.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ComprobacionConsola implements CommandLineRunner {

    private static final int MATRIX = 207992;
    private static final String USUARIO = "prueba";
    private static final String LISTA = "Ciencia ficción";

    private final MovieRepository movieRepository;
    private final RoleRepository roleRepository;
    private final ActorRepository actorRepository;
    private final DirectorRepository directorRepository;
    private final GenreRepository genreRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final MovieListRepository movieListRepository;

    @Override
    @Transactional
    public void run(String... args) {
        comprobacion1();
        comprobacion2();
        comprobacion3();
        comprobacion4();
        comprobacion5();
        comprobacion6();
        comprobacion7();
        comprobacion8();
        comprobacion9();
        comprobacion10();
    }

    private void titulo(int numero, String texto) {
        System.out.println("\n== " + numero + " · " + texto + " ==");
    }

    private void comprobacion1() {
        titulo(1, "Ficha de la película " + MATRIX);
        Optional<Movie> encontrada = movieRepository.findById(MATRIX);
        if (encontrada.isEmpty()) {
            throw new IllegalArgumentException("No existe la película " + MATRIX);
        }
        Movie pelicula = encontrada.get();

        List<String> generos = new ArrayList<>();
        for (Genre genero : pelicula.getGenres()) {
            generos.add(genero.getName());
        }
        Collections.sort(generos);

        List<String> directores = new ArrayList<>();
        for (Director director : pelicula.getDirectors()) {
            directores.add(director.getFirst_name() + " " + director.getLast_name());
        }
        Collections.sort(directores);

        System.out.println(pelicula.getName() + ", " + pelicula.getYear() + ", " + pelicula.getRating());
        System.out.println("Géneros: " + generos);
        System.out.println("Directores: " + directores);
    }

    private void comprobacion2() {
        titulo(2, "Reparto de la película " + MATRIX);
        List<Role> papeles = roleRepository.repartoDePelicula(MATRIX);
        System.out.println(papeles.size() + " papeles");
        for (Role papel : papeles) {
            System.out.println(papel.getActor().getFirst_name() + " " + papel.getActor().getLast_name()
                    + " (" + papel.getCharacterName() + ")");
        }
    }

    private void comprobacion3() {
        titulo(3, "Filmografía de Kevin Bacon");
        List<Role> papeles = roleRepository.filmografiaDeActor("Kevin", "Bacon");
        System.out.println(papeles.size() + " películas");
        for (Role papel : papeles) {
            System.out.println(papel.getMovie().getName() + " (" + papel.getMovie().getYear()
                    + ") · " + papel.getCharacterName());
        }
    }

    private void comprobacion4() {
        titulo(4, "Películas de Quentin Tarantino");
        mostrarPeliculas(movieRepository.buscarPorDirector("Quentin", "Tarantino"));
    }

    private void comprobacion5() {
        titulo(5, "Películas de Sci-Fi, de mayor a menor nota");
        mostrarPeliculas(movieRepository.findByGenresNameOrderByRatingDesc("Sci-Fi"));
    }

    private void comprobacion6() {
        titulo(6, "Las 10 películas con mejor nota");
        mostrarPeliculas(movieRepository.findTop10ByOrderByRatingDescNameAsc());
    }

    private void comprobacion7() {
        titulo(7, "Películas sin nota");
        mostrarPeliculas(movieRepository.findByRatingIsNull());
    }

    private void comprobacion8() {
        titulo(8, "Películas cuyo título contiene «the»");
        mostrarPeliculas(movieRepository.findByNameContainingIgnoreCase("the"));
    }

    private void mostrarPeliculas(List<Movie> peliculas) {
        System.out.println(peliculas.size() + " películas");
        for (Movie pelicula : peliculas) {
            System.out.println(pelicula.getName() + " (" + pelicula.getYear() + ") · " + pelicula.getRating());
        }
    }

    private void comprobacion9() {
        titulo(9, "Usuario, comentario y lista de prueba");

        User usuario = userRepository.findByUsername(USUARIO).orElse(null);
        if (usuario == null) {
            usuario = new User();
            usuario.setUsername(USUARIO);
            usuario.setEmail("prueba@imdb.com");
            usuario.setPassword("prueba");
            usuario.setUserRole(UserRole.USER);
            usuario = userRepository.save(usuario);
        }

        Optional<Movie> matrix = movieRepository.findById(MATRIX);
        if (matrix.isEmpty()) {
            throw new IllegalArgumentException("No existe la película " + MATRIX);
        }

        if (commentRepository.countByUserUsernameAndMovieId(USUARIO, MATRIX) == 0) {
            Comment comentario = new Comment();
            comentario.setText("Una película que marcó una época");
            comentario.setUser(usuario);
            comentario.setMovie(matrix.get());
            commentRepository.save(comentario);
        }

        if (movieListRepository.findByUserUsernameAndName(USUARIO, LISTA).isEmpty()) {
            MovieList lista = new MovieList();
            lista.setName(LISTA);
            lista.setUser(usuario);
            lista.getMovies().addAll(movieRepository.findByGenresNameOrderByRatingDesc("Sci-Fi"));
            movieListRepository.save(lista);
        }

        System.out.println("Películas de la lista «" + LISTA + "»: "
                + movieListRepository.contarPeliculas(USUARIO, LISTA));
        System.out.println("Comentarios de la película " + MATRIX + ": "
                + commentRepository.countByMovieId(MATRIX));
    }

    private void comprobacion10() {
        titulo(10, "Crear y borrar una película de prueba");

        Director director = directorRepository.buscarPorNombre("Quentin", "Tarantino").orElse(null);
        Genre genero = genreRepository.findByName("Sci-Fi").orElse(null);
        Actor bacon = actorRepository.buscarPorNombre("Kevin", "Bacon").orElse(null);
        User usuario = userRepository.findByUsername(USUARIO).orElse(null);
        MovieList lista = movieListRepository.findByUserUsernameAndName(USUARIO, LISTA).orElse(null);
        if (director == null || genero == null || bacon == null || usuario == null || lista == null) {
            throw new IllegalArgumentException("Faltan datos: se crean en la comprobación 9");
        }

        Movie pelicula = new Movie();
        pelicula.setName("Película de prueba");
        pelicula.setYear(2026);
        pelicula.setRating(5.0f);
        pelicula.getDirectors().add(director);
        pelicula.getGenres().add(genero);
        pelicula = movieRepository.save(pelicula);

        Role papel = new Role();
        papel.setActor(bacon);
        papel.setMovie(pelicula);
        papel.setCharacterName("Personaje de prueba");
        roleRepository.save(papel);
        pelicula.getRoles().add(papel);

        Comment comentario = new Comment();
        comentario.setText("Comentario de prueba");
        comentario.setUser(usuario);
        comentario.setMovie(pelicula);
        commentRepository.save(comentario);
        pelicula.getComments().add(comentario);

        lista.getMovies().add(pelicula);
        movieListRepository.save(lista);

        mostrarEstado("Antes del borrado", pelicula.getId());

        for (MovieList l : movieListRepository.findByMoviesId(pelicula.getId())) {
            l.getMovies().remove(pelicula);
        }
        movieRepository.delete(pelicula);

        mostrarEstado("Después del borrado", pelicula.getId());
    }

    private void mostrarEstado(String momento, Integer peliculaId) {
        System.out.println(momento + ":");
        System.out.println("  Películas de Kevin Bacon: "
                + roleRepository.filmografiaDeActor("Kevin", "Bacon").size());
        System.out.println("  Películas de la lista: " + movieListRepository.contarPeliculas(USUARIO, LISTA));
        System.out.println("  Papeles de la película de prueba: " + roleRepository.countByMovieId(peliculaId));
        System.out.println("  Comentarios de la película de prueba: " + commentRepository.countByMovieId(peliculaId));
    }
}
