package com.mateomv66.imdb.dto;

/**
 * Datos mínimos de una película: para rankings, filmografías y listas.
 */
public record MovieSummary(Integer id, String name, Integer year, Float rating) {
}
