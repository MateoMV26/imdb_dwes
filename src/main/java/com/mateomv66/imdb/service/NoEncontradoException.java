package com.mateomv66.imdb.service;

/**
 * Se lanza cuando se pide un elemento que no existe. La capa web la traduce a un 404.
 */
public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
