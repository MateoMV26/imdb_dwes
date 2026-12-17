package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
