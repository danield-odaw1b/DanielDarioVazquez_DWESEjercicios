package org.example.crudalumnos.controller;

import jakarta.validation.Valid;
import org.example.crudalumnos.errors.FindException;
import org.example.crudalumnos.errors.StateException;
import org.example.crudalumnos.model.Alumno;
import org.example.crudalumnos.service.AlumnoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class AlumnoController {
    private AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }


    @GetMapping("/")
    public String mostrarMenu(){
        return "menu";
    }

    @GetMapping("/alumnos")
    public String mostrarListado(@RequestParam(defaultValue = "")String busqueda , Model model){
        model.addAttribute("lista", alumnoService.contienenPalabra(busqueda));
        return "listado";
    }

    @GetMapping("/alumnos/{id}")
    public String mostrarDetalles(@PathVariable("id")Long id, Model model){
        try {
            model.addAttribute("alumno", alumnoService.obtenerPorId(id));
            return "detalles";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "errorId";
        }
    }

    @GetMapping("/alumnos/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("alumnoNuevo", new Alumno());
        return "nuevo";
    }

    @PostMapping("/alumnos/nuevo")
    public String guardarAlumno(@Valid @ModelAttribute("alumnoNuevo") Alumno alumnoNuevo,
                                BindingResult errores, Model model, RedirectAttributes flash){
        try {
            if (errores.hasErrors()){
                return "nuevo";
            }
           alumnoService.buscarPorUsuario(alumnoNuevo.getNombreUsuario());
            alumnoService.guardarAlumno(alumnoNuevo);
            flash.addFlashAttribute("mensaje", "Se ha guardado al alumno: "
                    + alumnoNuevo.getNombre() + " con id: " + alumnoNuevo.getId() + ", " + alumnoNuevo.getEdad() + " años"
                    + " y nombre de usuario: " + alumnoNuevo.getNombreUsuario());
            return "redirect:/alumnos";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "nuevo";
        }
    }

    @PostMapping("/alumnos/{id}/activar")
    public String activarAlumno(@PathVariable("id")Long id, Model model, RedirectAttributes flash){
        try {
            alumnoService.cambiarEstado(id, true);
            return "redirect:/alumnos";
        } catch (StateException e) {
            flash.addFlashAttribute("mensaje", e.getMessage() + "activado");
            return "redirect:/alumnos";
        } catch (FindException e) {
            flash.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/alumnos";
        }
    }

    @PostMapping("/alumnos/{id}/desactivar")
    public String desactivarAlumno(@PathVariable("id")Long id, Model model, RedirectAttributes flash) {
        try {
            alumnoService.cambiarEstado(id, false);
            return "redirect:/alumnos";
        } catch (StateException e) {
            flash.addFlashAttribute("mensaje", e.getMessage() + "desactivado");
            return "redirect:/alumnos";
        } catch (FindException e) {
            flash.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/alumnos";
        }
    }

    @PostMapping("/alumnos/{id}/eliminar")
    public String eliminarAlumno(@PathVariable("id")Long id, RedirectAttributes flash){
        try {
            alumnoService.borrarAlumno(id);
            return "redirect:/alumnos";
        } catch (Exception e) {
            flash.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/alumnos";
        }
    }

    @GetMapping("/alumnos/{id}/editar")
    public String editarAlumno(@PathVariable("id")Long id, Model model){
        model.addAttribute("alumnoNuevo", alumnoService.obtenerPorId(id));
        return "nuevo";
    }

    @PostMapping("/alumnos/{id}/editar")
    public String guardarCambios(@PathVariable("id")Long id,
                                 @Valid @ModelAttribute("alumnoNuevo") Alumno alumnoNuevo, BindingResult errores,
                                    RedirectAttributes flash, Model model){
        try {
            if (errores.hasErrors()){
                return "nuevo";
            }
            alumnoService.editarAlumno(alumnoNuevo);
            flash.addFlashAttribute("mensaje", "Se ha editado al alumno: "
                    + alumnoNuevo.getNombre() + " con id: " + alumnoNuevo.getId() + ", " + alumnoNuevo.getEdad() + " años"
                    + " y nombre de usuario: " + alumnoNuevo.getNombreUsuario());
            return "redirect:/alumnos";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "nuevo";
        }
    }
}
