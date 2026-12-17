package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Reparto de una película, ordenado por apellido del actor (desempate por nombre)
    @Query("select r from Role r join fetch r.actor a where r.movie.id = :movieId "
            + "order by a.lastName asc, a.firstName asc")
    List<Role> findCastByMovie(@Param("movieId") Integer movieId);

    // Filmografía de un actor: la consulta parte de Role y ordena por año de la película
    @Query("select r from Role r join fetch r.movie m where r.actor.id = :actorId "
            + "order by m.year asc, m.name asc")
    List<Role> findFilmographyByActor(@Param("actorId") Integer actorId);
}
