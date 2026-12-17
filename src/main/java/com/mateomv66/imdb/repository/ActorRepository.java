package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Integer> {
}
