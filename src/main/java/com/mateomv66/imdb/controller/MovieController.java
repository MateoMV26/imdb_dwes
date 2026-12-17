package com.mateomv66.imdb.controller;

import com.mateomv66.imdb.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Páginas de consulta de las películas (solo GET), bajo la ruta {@code /movies}.
 */
@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Muestra la ficha de una película.
     *
     * @param id    identificador, tomado de la ruta
     * @param model modelo donde se deja el DTO
     * @return la vista {@code movies/detail}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("movie", movieService.buscarPorId(id));
        return "movies/detail";
    }
}
