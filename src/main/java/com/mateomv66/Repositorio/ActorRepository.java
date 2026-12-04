package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ActorRepository extends JpaRepository<Actor, Integer>{
    @Query("select a from Actor a where a.first_name = :nombre and a.last_name = :apellido")
    Optional<Actor> buscarPorNombre(@Param("nombre") String nombre, @Param("apellido") String apellido);
}
