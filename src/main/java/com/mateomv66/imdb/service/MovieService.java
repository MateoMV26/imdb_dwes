package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.MovieDetail;
import com.mateomv66.imdb.dto.MovieSummary;

import java.util.List;

/**
 * Consultas sobre las películas.
 */
public interface MovieService {

    /**
     * Devuelve el ranking: las 10 películas mejor valoradas, con desempate por título.
     * Las películas sin nota no entran.
     *
     * @return las 10 primeras películas del ranking
     */
    List<MovieSummary> ranking();

    /**
     * Devuelve la ficha de una película con directores, géneros, reparto (por apellido del actor)
     * y comentarios (del más reciente al más antiguo).
     *
     * @param id identificador de la película
     * @return la ficha de la película
     * @throws NoEncontradoException si no existe ninguna película con ese id
     */
    MovieDetail buscarPorId(Integer id);
}
