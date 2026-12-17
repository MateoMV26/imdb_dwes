package com.mateomv66.imdb.controller;

import com.mateomv66.imdb.service.MovieListService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Páginas de consulta de las listas de películas (solo GET), bajo la ruta {@code /lists}.
 */
@Controller
@RequestMapping("/lists")
public class MovieListController {

    private final MovieListService listService;

    public MovieListController(MovieListService listService) {
        this.listService = listService;
    }

    /**
     * Muestra la ficha de una lista.
     *
     * @param id    identificador, tomado de la ruta
     * @param model modelo donde se deja el DTO
     * @return la vista {@code lists/detail}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("list", listService.buscarPorId(id));
        return "lists/detail";
    }
}
