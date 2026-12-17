package com.mateomv66.imdb.dto;

import java.util.List;

/**
 * Ficha de un actor con su filmografía ordenada por año.
 */
public record ActorDetail(Integer id, String fullName, List<RoleSummary> filmography) {
}
