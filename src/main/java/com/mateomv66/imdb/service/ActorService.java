package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.ActorDetail;

/**
 * Consultas sobre los actores.
 */
public interface ActorService {

    /**
     * Devuelve la ficha de un actor con su filmografía ordenada por año de la película.
     *
     * @param id identificador del actor
     * @return la ficha del actor
     * @throws NoEncontradoException si no existe ningún actor con ese id
     */
    ActorDetail buscarPorId(Integer id);
}
