package com.mateomv66.imdb.dto;

import java.util.List;

/**
 * Ficha de una película con sus directores, géneros, reparto y comentarios.
 */
public record MovieDetail(Integer id, String name, Integer year, Float rating, String posterUrl,
                          List<PersonSummary> directors, List<String> genres,
                          List<CastMember> cast, List<CommentView> comments) {
}
