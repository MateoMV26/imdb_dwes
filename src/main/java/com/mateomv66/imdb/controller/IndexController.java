package com.mateomv66.imdb.controller;

import com.mateomv66.imdb.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Portada: el ranking de las 10 películas mejor valoradas.
 */
@Controller
public class IndexController {

    private final MovieService movieService;

    public IndexController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Muestra la portada con el ranking.
     *
     * @param model modelo donde se deja el ranking
     * @return la vista {@code index}
     */
    @GetMapping({"/", "/index"})
    public String index(Model model) {
        model.addAttribute("ranking", movieService.ranking());
        return "index";
    }
}
