package com.mateomv66.imdb.dto;

import java.time.LocalDateTime;

/**
 * Comentario ya preparado para la página: autor resuelto y si fue editado.
 */
public record CommentView(String author, String text, LocalDateTime createdAt, boolean edited) {
}
