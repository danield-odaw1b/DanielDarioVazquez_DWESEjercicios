package com.dwes.protectora.preguntas;

import java.time.LocalDate;
import java.util.List;

import com.dwes.protectora.model.Especie;
import com.dwes.protectora.model.FichaVeterinaria;
import com.dwes.protectora.servicio.Servicio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Página /preguntas. En cada pregunta, sustituye el null por la llamada a tu servicio,
 * con los valores que da el enunciado como parámetros.
 */
@Controller
public class PreguntasController {
    private Servicio servicio;

    public PreguntasController(Servicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/preguntas")
    public String preguntas(Model model) {
        List<Pregunta> preguntas = List.of(
            Pregunta.lista("P1", "Animales de la especie «Gato», por nombre", 20, "Bambi", servicio.pregunta1("Gato")),
            Pregunta.lista("P2", "Animales sin adoptar, del que lleva más tiempo en la protectora al que menos", 42, "Kai", servicio.pregunta2()),
            Pregunta.lista("P3", "Animales que ingresaron en 2025, por fecha de ingreso", 12, "Nube", servicio.pregunta3(LocalDate.of(2025, 01, 01), LocalDate.of(2025,12,31))),
            Pregunta.lista("P4", "Animales nacidos en 2015 o antes, del más viejo al más joven y, si nacieron el mismo año, por nombre", 18, "Coco", servicio.pregunta4(2015)),
            Pregunta.lista("P5", "Animales cuyo nombre empieza por «b», por nombre", 5, "Bambi", servicio.pregunta5("b")),
            Pregunta.lista("P6", "Perros sin vacunar, por nombre", 9, "Canela", servicio.pregunta6("Perro")),
            Pregunta.lista("P7", "Animales que cuida la voluntaria con email lucia@protectora.org, por nombre", 12, "Canela", servicio.pregunta7("lucia@protectora.org")),
            Pregunta.lista("P8", "Animales que no tienen ningún voluntario, por nombre", 5, "Dante", servicio.pregunta8()),
            Pregunta.lista("P9", "Animales cuya última revisión fue antes del 1 de enero de 2025, de la más antigua a la más reciente", 25, "Zoe", servicio.pregunta9(LocalDate.of(2025, 01, 01))),
            Pregunta.numero("P10", "¿Cuántos gatos hay sin adoptar?", 13, servicio.pregunta10("Gato")),
            Pregunta.siNo("P11", "¿Hay algún animal sin ficha veterinaria?", true, servicio.pregunta11()),
            Pregunta.lista("P12", "Especies, de la que tiene más animales sin adoptar a la que menos", 4, "Perro", servicio.pregunta12()),
            Pregunta.lista("P13", "Voluntarios que cuidan a más de 12 animales, por nombre", 3, "Bruno Peña", servicio.pregunta13()),
            Pregunta.lista("P14", "Los tres animales sin adoptar que llevan más tiempo en la protectora", 3, "Kai", servicio.pregunta14()),
            Pregunta.lista("P15", "Animales nacidos entre 2018 y 2021, por nombre", 10, "Copo", servicio.pregunta15(2018, 2021)),
            Pregunta.lista("P16", "Animales cuyo nombre contiene «la», por nombre", 5, "Canela", servicio.pregunta16("la")),
            Pregunta.lista("P17", "Especies de los animales que cuida la voluntaria con email lucia@protectora.org, sin -repetir, por nombre", 4, "Conejo", servicio.pregunta17("lucia@protectora.org")),
            Pregunta.decimal("P18", "Año de nacimiento medio de los animales", 2018.25, servicio.pregunta18()),
            Pregunta.lista("P19", "Animales que ha adoptado Hugo Barreiro, por nombre", 4, "Copo", servicio.pregunta19("Hugo Barreiro")));
        model.addAttribute("preguntas", preguntas);
        model.addAttribute("correctas", preguntas.stream().filter(Pregunta::isCorrecta).count());
        return "preguntas";
    }

    /** P20: se ejecuta al pulsar el botón de la página. Sustituye el null por la llamada a tu servicio. */
    @PostMapping("/preguntas/esterilizar")
    public String esterilizar(RedirectAttributes atributos) {
        Integer modificadas = null;
        atributos.addFlashAttribute("modificadas", modificadas);
        return "redirect:/preguntas";
    }
}
