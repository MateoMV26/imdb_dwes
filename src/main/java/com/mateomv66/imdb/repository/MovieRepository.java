package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // Ranking: las 10 mejor valoradas, desempate por título. Las películas sin nota quedan fuera.
    List<Movie> findTop10ByRatingIsNotNullOrderByRatingDescNameAsc();

    // Películas de un director, de la más antigua a la más reciente (desempate por título)
    @Query("select m from Movie m join m.directors d where d.id = :directorId order by m.year asc, m.name asc")
    List<Movie> findByDirectorOrderByYear(@Param("directorId") Integer directorId);

    // Películas de una lista, ordenadas por título
    @Query("select m from MovieList l join l.movies m where l.id = :listId order by m.name asc")
    List<Movie> findByListOrderByName(@Param("listId") Long listId);
}
