package org.example.huerto.controllers;

import org.example.huerto.model.Planta;
import org.example.huerto.service.PlantaService;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/plantas")
public class PlantaController {

    private PlantaService plantaService;

    public PlantaController(PlantaService plantaService) { this.plantaService = plantaService;}

    @GetMapping()
    public String mostrarLista(Model model){
        model.addAttribute("lista", plantaService.obtenerPlantas());
        return "index";
    }

    @PostMapping("/{id}/cosechar")
    public String cosechar(@PathVariable("id") Long id, Model model){
        plantaService.cosecharPlanta(id);
        model.addAttribute("lista", plantaService.obtenerPlantas());
        return "redirect:/plantas";
    }

    @GetMapping("/nueva")
    public String mostrarNueva(Model model) {
        model.addAttribute("planta", new Planta());
        return "nueva";
    }

    @PostMapping("/nueva")
    public String crearPlanta(@ModelAttribute("nuevaPlanta")Planta nuevaPlanta, Model model, RedirectAttributes flash) {
        try {
            plantaService.crear(nuevaPlanta);
            model.addAttribute("lista", plantaService.obtenerPlantas());
            flash.addFlashAttribute("mensaje", "Se ha creado la planta "
                    + nuevaPlanta.getNombre() + " con ID: " + nuevaPlanta.getId());
            return "redirect:/plantas";
        } catch (Exception e){
            model.addAttribute("error", e.getMessage());
            model.addAttribute("lista", plantaService.obtenerPlantas());
            return "redirect:/plantas";
        }
    }
}
