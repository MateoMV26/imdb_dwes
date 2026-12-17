package com.mateomv66.imdb.dto;

/**
 * Una línea del reparto de una película: el actor y el personaje que interpreta.
 */
public record CastMember(Integer actorId, String actorName, String characterName) {
}
