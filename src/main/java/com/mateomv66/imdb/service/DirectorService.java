package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.DirectorDetail;

/**
 * Consultas sobre los directores.
 */
public interface DirectorService {

    /**
     * Devuelve la ficha de un director con sus películas ordenadas por año.
     *
     * @param id identificador del director
     * @return la ficha del director
     * @throws NoEncontradoException si no existe ningún director con ese id
     */
    DirectorDetail buscarPorId(Integer id);
}
