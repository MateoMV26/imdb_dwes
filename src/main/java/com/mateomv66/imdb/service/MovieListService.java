package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.MovieListDetail;

/**
 * Consultas sobre las listas de películas.
 */
public interface MovieListService {

    /**
     * Devuelve la ficha de una lista con su propietario y sus películas ordenadas por título.
     * Cualquiera puede verla conociendo su id.
     *
     * @param id identificador de la lista
     * @return la ficha de la lista
     * @throws NoEncontradoException si no existe ninguna lista con ese id
     */
    MovieListDetail buscarPorId(Long id);
}
