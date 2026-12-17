package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.MovieListDetail;
import com.mateomv66.imdb.dto.MovieSummary;
import com.mateomv66.imdb.model.Movie;
import com.mateomv66.imdb.model.MovieList;
import com.mateomv66.imdb.repository.MovieListRepository;
import com.mateomv66.imdb.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovieListServiceImpl implements MovieListService {

    private final MovieListRepository movieListRepository;
    private final MovieRepository movieRepository;

    public MovieListServiceImpl(MovieListRepository movieListRepository, MovieRepository movieRepository) {
        this.movieListRepository = movieListRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public MovieListDetail buscarPorId(Long id) {
        Optional<MovieList> list = movieListRepository.findById(id);
        if (list.isEmpty()) {
            throw new NoEncontradoException("No existe la lista " + id);
        }
        List<MovieSummary> movies = new ArrayList<>();
        for (Movie movie : movieRepository.findByListOrderByName(id)) {
            movies.add(new MovieSummary(movie.getId(), movie.getName(), movie.getYear(), movie.getRating()));
        }
        MovieList l = list.get();
        // El propietario es LAZY: se lee aquí, dentro de la transacción
        return new MovieListDetail(l.getId(), l.getName(), l.getDescription(),
                l.getOwner().getUsername(), movies);
    }
}
