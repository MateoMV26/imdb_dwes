package com.mateomv66.imdb.dto;

import java.util.List;

/**
 * Ficha de un director con sus películas ordenadas por año.
 */
public record DirectorDetail(Integer id, String fullName, List<MovieSummary> movies) {
}
