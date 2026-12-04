package com.mateomv66.Repositorio;
import com.mateomv66.Modelo.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long>{
    long countByMovieId(Integer movieId);
    long countByUserUsernameAndMovieId(String username, Integer movieId);
}
