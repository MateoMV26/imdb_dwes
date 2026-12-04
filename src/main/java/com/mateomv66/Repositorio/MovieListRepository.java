package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MovieListRepository extends JpaRepository<MovieList, Long>{
    Optional<MovieList> findByUserUsernameAndName(String username, String name);

    List<MovieList> findByMoviesId(Integer movieId);

    @Query("select count(m) from MovieList l join l.movies m "
            + "where l.user.username = :username and l.name = :nombre")
    long contarPeliculas(@Param("username") String username, @Param("nombre") String nombre);
}
