package org.example.agendadecontactos.controlador;

import jakarta.validation.Valid;
import org.example.agendadecontactos.modelo.Contacto;
import org.example.agendadecontactos.servicio.ContactoServicioImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactoController {
    private ContactoServicioImpl servicio;

    public ContactoController(ContactoServicioImpl servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/contactos")
    public String mostrarContactos(Model model){
        model.addAttribute("lista", servicio.listar());
        return "contactos";
    }

    @GetMapping("/contactos/nuevo")
    public String mostrarAltaContacto(Model model){
        model.addAttribute("contacto", new Contacto());
        return "alta";
    }

    @PostMapping("/contactos/nuevo")
    public String darDeAlta(@Valid @ModelAttribute("contacto")Contacto contacto, BindingResult errores, Model model){
        if (errores.hasErrors()) {
            return "alta";
        }
        servicio.guardarContacto(contacto);
        return "redirect:/contactos";
    }
}
