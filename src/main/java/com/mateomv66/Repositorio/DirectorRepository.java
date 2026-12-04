package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface DirectorRepository extends JpaRepository<Director, Integer>{
    @Query("select d from Director d where d.first_name = :nombre and d.last_name = :apellido")
    Optional<Director> buscarPorNombre(@Param("nombre") String nombre, @Param("apellido") String apellido);
}
