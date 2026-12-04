package org.example.practicaservidorud1.controller;

import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import org.example.practicaservidorud1.dto.AnimalDTO;
import org.example.practicaservidorud1.model.Animal;
import org.example.practicaservidorud1.service.AnimalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
//Todo lo que entre por este controlador empieza por /animal
@RequestMapping("/animal")
public class AnimalController {

    AnimalService animalService;

    //Inyectamos el servicio por constructor
    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    //Pasamos información a la vista mediante model
    //Va a mostrar el listado de animales
    //Y un formulario para crear nuevos animales
    @GetMapping()
    public String mostrarAnimales(Model model){
        model.addAttribute("lista", animalService.obtenerAnimales());
        //Preparamos el objeto del formulario
        model.addAttribute("nuevoAnimal", new Animal());
        return "home";
    }

    //Recibimos los datos del formulario (un animal nuevo)
    //@Valid aplica las validaciones que hayamos hecho sobre el modelo
    @PostMapping()
    public String guardarAnimal(@Valid @ModelAttribute("nuevoAnimal") AnimalDTO animalFormularioDTO, BindingResult errores, Model model, RedirectAttributes flash){
        //Comprobamos que no hay errores, si los hay, volvemos para atrás al formulario
        try {
            if(errores.hasErrors()){
                model.addAttribute("lista", animalService.obtenerAnimales());
                return "home";
            }
            //Llamamos al servicio para crear un animal
            AnimalDTO animal = animalService.crear(animalFormularioDTO);

            flash.addFlashAttribute("mensaje",
                    "Se ha creado el animal "
                            + animal.getNombre()
                            + " con id: " + animal.getId());
            return "redirect:/animal";

        } catch(ValidationException e) {
            errores.reject("errorValidacion", e.getMessage());
            return "home";
        }
    }

}
