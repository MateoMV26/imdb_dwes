package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, Integer>{
    Optional<Genre> findByName(String name);
}
