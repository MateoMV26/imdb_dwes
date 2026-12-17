package com.mateomv66.imdb.dto;

/**
 * Una película de la filmografía de un actor, con el personaje que interpretó.
 */
public record RoleSummary(Integer movieId, String movieName, Integer year, String characterName) {
}
