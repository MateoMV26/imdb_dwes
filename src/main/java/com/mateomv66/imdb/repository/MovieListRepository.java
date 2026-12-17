package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieListRepository extends JpaRepository<MovieList, Long> {
}
