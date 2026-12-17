package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.DirectorDetail;
import com.mateomv66.imdb.dto.MovieSummary;
import com.mateomv66.imdb.model.Director;
import com.mateomv66.imdb.model.Movie;
import com.mateomv66.imdb.repository.DirectorRepository;
import com.mateomv66.imdb.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DirectorServiceImpl implements DirectorService {

    private final DirectorRepository directorRepository;
    private final MovieRepository movieRepository;

    public DirectorServiceImpl(DirectorRepository directorRepository, MovieRepository movieRepository) {
        this.directorRepository = directorRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DirectorDetail buscarPorId(Integer id) {
        Optional<Director> director = directorRepository.findById(id);
        if (director.isEmpty()) {
            throw new NoEncontradoException("No existe el director " + id);
        }
        List<MovieSummary> movies = new ArrayList<>();
        for (Movie movie : movieRepository.findByDirectorOrderByYear(id)) {
            movies.add(new MovieSummary(movie.getId(), movie.getName(), movie.getYear(), movie.getRating()));
        }
        return new DirectorDetail(director.get().getId(),
                director.get().getFirstName() + " " + director.get().getLastName(), movies);
    }
}
