package com.mateomv66.imdb.dto;

import java.util.List;

/**
 * Ficha de una lista de películas con su propietario y sus películas ordenadas por título.
 */
public record MovieListDetail(Long id, String name, String description, String owner,
                              List<MovieSummary> movies) {
}
