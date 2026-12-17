package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GenreRepository extends JpaRepository<Genre, Integer> {

    // Géneros de una película, ordenados por nombre
    List<Genre> findByMoviesIdOrderByNameAsc(Integer movieId);
}
