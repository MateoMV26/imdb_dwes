package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.CastMember;
import com.mateomv66.imdb.dto.CommentView;
import com.mateomv66.imdb.dto.MovieDetail;
import com.mateomv66.imdb.dto.MovieSummary;
import com.mateomv66.imdb.dto.PersonSummary;
import com.mateomv66.imdb.model.Comment;
import com.mateomv66.imdb.model.Director;
import com.mateomv66.imdb.model.Genre;
import com.mateomv66.imdb.model.Movie;
import com.mateomv66.imdb.model.Role;
import com.mateomv66.imdb.repository.CommentRepository;
import com.mateomv66.imdb.repository.GenreRepository;
import com.mateomv66.imdb.repository.MovieRepository;
import com.mateomv66.imdb.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final RoleRepository roleRepository;
    private final CommentRepository commentRepository;
    private final GenreRepository genreRepository;

    // Inyección por constructor: Spring llama a este constructor y le pasa los repositorios
    public MovieServiceImpl(MovieRepository movieRepository, RoleRepository roleRepository,
                            CommentRepository commentRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.roleRepository = roleRepository;
        this.commentRepository = commentRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieSummary> ranking() {
        List<MovieSummary> resultado = new ArrayList<>();
        for (Movie movie : movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc()) {
            resultado.add(new MovieSummary(movie.getId(), movie.getName(), movie.getYear(), movie.getRating()));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public MovieDetail buscarPorId(Integer id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isEmpty()) {
            throw new NoEncontradoException("No existe la película " + id);
        }

        // Los directores son una relación LAZY: se recorren aquí, dentro de la transacción
        List<PersonSummary> directors = new ArrayList<>();
        for (Director director : movie.get().getDirectors()) {
            directors.add(new PersonSummary(director.getId(),
                    director.getFirstName() + " " + director.getLastName()));
        }

        List<String> genres = new ArrayList<>();
        for (Genre genre : genreRepository.findByMoviesIdOrderByNameAsc(id)) {
            genres.add(genre.getName());
        }

        List<CastMember> cast = new ArrayList<>();
        for (Role role : roleRepository.findCastByMovie(id)) {
            cast.add(new CastMember(role.getActor().getId(),
                    role.getActor().getFirstName() + " " + role.getActor().getLastName(),
                    role.getCharacterName()));
        }

        List<CommentView> comments = new ArrayList<>();
        for (Comment comment : commentRepository.findByMovieNewestFirst(id)) {
            // Si el usuario está dado de baja no se muestra su nombre
            String author = comment.getAuthor().isActive()
                    ? comment.getAuthor().getUsername()
                    : "Usuario dado de baja";
            comments.add(new CommentView(author, comment.getText(), comment.getCreatedAt(),
                    comment.getUpdatedAt() != null));
        }

        Movie m = movie.get();
        return new MovieDetail(m.getId(), m.getName(), m.getYear(), m.getRating(), m.getPosterUrl(),
                directors, genres, cast, comments);
    }
}
