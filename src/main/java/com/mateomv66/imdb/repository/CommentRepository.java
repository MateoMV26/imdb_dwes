package com.mateomv66.imdb.repository;

import com.mateomv66.imdb.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Comentarios de una película, del más reciente al más antiguo; el autor se carga en la misma consulta
    @Query("select c from Comment c join fetch c.author where c.movie.id = :movieId order by c.createdAt desc")
    List<Comment> findByMovieNewestFirst(@Param("movieId") Integer movieId);
}
