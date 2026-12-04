package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Integer>{
    @Query("select r from Role r where r.movie.id = :movieId order by r.actor.last_name")
    List<Role> repartoDePelicula(@Param("movieId") Integer movieId);

    @Query("select r from Role r where r.actor.first_name = :nombre and r.actor.last_name = :apellido "
            + "order by r.movie.year")
    List<Role> filmografiaDeActor(@Param("nombre") String nombre, @Param("apellido") String apellido);

    long countByMovieId(Integer movieId);
}

