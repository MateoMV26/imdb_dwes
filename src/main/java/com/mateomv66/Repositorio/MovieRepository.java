package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer>{
    @Query("select m from Movie m join m.directors d "
            + "where d.first_name = :nombre and d.last_name = :apellido order by m.year")
    List<Movie> buscarPorDirector(@Param("nombre") String nombre, @Param("apellido") String apellido);

    List<Movie> findByGenresNameOrderByRatingDesc(String genero);

    List<Movie> findTop10ByOrderByRatingDescNameAsc();

    List<Movie> findByRatingIsNull();

    List<Movie> findByNameContainingIgnoreCase(String texto);
}
