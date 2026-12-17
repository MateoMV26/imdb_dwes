package com.mateomv66.imdb.controller;

import com.mateomv66.imdb.service.ActorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Páginas de consulta de los actores (solo GET), bajo la ruta {@code /actors}.
 */
@Controller
@RequestMapping("/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    /**
     * Muestra la ficha de un actor.
     *
     * @param id    identificador, tomado de la ruta
     * @param model modelo donde se deja el DTO
     * @return la vista {@code actors/detail}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("actor", actorService.buscarPorId(id));
        return "actors/detail";
    }
}
