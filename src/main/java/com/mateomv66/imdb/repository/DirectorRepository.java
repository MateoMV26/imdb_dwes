package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Director;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DirectorRepository extends JpaRepository<Director, Integer> {
}
