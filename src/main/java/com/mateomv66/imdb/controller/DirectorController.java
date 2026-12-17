package com.mateomv66.imdb.controller;

import com.mateomv66.imdb.service.DirectorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Páginas de consulta de los directores (solo GET), bajo la ruta {@code /directors}.
 */
@Controller
@RequestMapping("/directors")
public class DirectorController {

    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    /**
     * Muestra la ficha de un director.
     *
     * @param id    identificador, tomado de la ruta
     * @param model modelo donde se deja el DTO
     * @return la vista {@code directors/detail}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("director", directorService.buscarPorId(id));
        return "directors/detail";
    }
}
