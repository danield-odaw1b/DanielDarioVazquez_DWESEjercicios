package com.dwes.protectora.comprobacion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.metamodel.Attribute;
import jakarta.persistence.metamodel.EntityType;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Página /comprobar. Lanza consultas JPQL sobre tus entidades y compara el
 * resultado con el esperado. No forma parte del ejercicio y no hace falta
 * tocarla: usa el EntityManager directamente y reflexión para poder comprobar
 * entidades que todavía no existen o no tienen repositorio.
 */
@Controller
public class ComprobacionController {

    private static final String DOMINIO = "com.dwes.protectora.domain.";

    @PersistenceContext
    private EntityManager entityManager;

    private final PlatformTransactionManager transactionManager;

    public ComprobacionController(PlatformTransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }

    @GetMapping("/comprobar")
    public String comprobar(Model model) {
        List<Comprobacion> comprobaciones = List.of(
            new Comprobacion("Especie", "Se leen las especies",
                    "select count(e) from Especie e",
                    "4"),
            new Comprobacion("Especie", "El nombre de una especie conserva el acento",
                    "select e.nombre from Especie e where e.id = 4",
                    "Hurón"),

            new Comprobacion("Animal", "Se leen los animales",
                    "select count(a) from Animal a",
                    "60"),
            new Comprobacion("Animal", "Año de nacimiento de Luna",
                    "select a.anioNacimiento from Animal a where a.nombre = 'Luna'",
                    "2023"),
            new Comprobacion("Animal", "Especie de Luna",
                    "select a.especie.nombre from Animal a where a.nombre = 'Luna'",
                    "Perro"),
            new Comprobacion("Animal", "Animales de la especie Perro, desde Especie",
                    "select size(e.animales) from Especie e where e.nombre = 'Perro'",
                    "26"),

            new Comprobacion("Animal", "Sexo de Luna",
                    "select a.sexo from Animal a where a.nombre = 'Luna'",
                    "HEMBRA"),
            new Comprobacion("Animal", "Sexo de Max",
                    "select a.sexo from Animal a where a.nombre = 'Max'",
                    "MACHO"),
            new Comprobacion("Animal", "La edad de Luna se calcula a partir de su año de nacimiento",
                    "Se lee la edad de Luna en Java",
                    String.valueOf(LocalDate.now().getYear() - 2023),
                    this::leerEdadDeLuna),
            new Comprobacion("Animal", "La edad no es un atributo persistente de Animal",
                    "Metamodelo de JPA",
                    "false",
                    this::edadEsPersistente),

            new Comprobacion("Ficha", "Se leen las fichas",
                    "select count(f) from FichaVeterinaria f",
                    "52"),
            new Comprobacion("Ficha", "¿Está vacunada Luna?",
                    "select a.ficha.vacunado from Animal a where a.nombre = 'Luna'",
                    "false"),
            new Comprobacion("Ficha", "Animales sin ficha",
                    "select count(a) from Animal a where a.ficha is null",
                    "8"),
            new Comprobacion("Ficha", "Animal al que pertenece la ficha 5, desde la ficha",
                    "select f.animal.nombre from FichaVeterinaria f where f.id = 5",
                    "Coco"),

            new Comprobacion("Adoptante", "Se leen los adoptantes",
                    "select count(ad) from Adoptante ad",
                    "10"),
            new Comprobacion("Adoptante", "Animales adoptados",
                    "select count(a) from Animal a where a.adoptante is not null",
                    "18"),
            new Comprobacion("Adoptante", "Quién adoptó a Lara",
                    "select a.adoptante.nombre from Animal a where a.nombre = 'Lara'",
                    "Iván Otero"),
            new Comprobacion("Adoptante", "Animales adoptados por Hugo Barreiro, desde Adoptante",
                    "select size(ad.animales) from Adoptante ad where ad.nombre = 'Hugo Barreiro'",
                    "4"),

            new Comprobacion("Voluntario", "Se leen los voluntarios",
                    "select count(v) from Voluntario v",
                    "8"),
            new Comprobacion("Voluntario", "Un voluntario por su email",
                    "select v.nombre from Voluntario v where v.email = 'lucia@protectora.org'",
                    "Lucía Méndez"),
            new Comprobacion("Voluntario", "Voluntarios de Luna",
                    "select count(v) from Animal a join a.voluntarios v where a.nombre = 'Luna'",
                    "3"),
            new Comprobacion("Voluntario", "Parejas animal-voluntario",
                    "select count(v) from Animal a join a.voluntarios v",
                    "103"),
            new Comprobacion("Voluntario", "Animales que atiende Irene Novo, desde Voluntario",
                    "select size(v.animales) from Voluntario v where v.email = 'irene@protectora.org'",
                    "21"),

            new Comprobacion("Ficha (ciclo de vida)", "Fichas tras guardar un animal con una ficha nueva y tras quitársela",
                    "Prueba dentro de una transacción que se deshace al terminar",
                    "53,52",
                    this::probarCicloDeLaFicha));
        for (Comprobacion c : comprobaciones) {
            try {
                Object resultado = c.getPrueba() != null
                        ? c.getPrueba().get()
                        : entityManager.createQuery(c.getConsulta()).getSingleResult();
                c.setObtenido(String.valueOf(resultado));
            } catch (RuntimeException e) {
                c.setError(resumen(e));
            }
        }
        model.addAttribute("comprobaciones", comprobaciones);
        model.addAttribute("correctas", comprobaciones.stream().filter(Comprobacion::isCorrecta).count());
        return "comprobar";
    }

    /**
     * Guarda un animal con una ficha nueva sin guardar la ficha aparte, cuenta las fichas,
     * le quita la ficha al animal y vuelve a contar. Todo dentro de una transacción que se
     * deshace al final, así que no deja datos en la base de datos. Usa reflexión para que
     * el proyecto compile aunque las clases de dominio todavía estén vacías.
     */
    private Object probarCicloDeLaFicha() {
        return new TransactionTemplate(transactionManager).execute(estado -> {
            try {
                BeanWrapper ficha = new BeanWrapperImpl(Class.forName(DOMINIO + "FichaVeterinaria"));
                ficha.setPropertyValue("vacunado", true);
                ficha.setPropertyValue("esterilizado", true);

                BeanWrapper animal = new BeanWrapperImpl(Class.forName(DOMINIO + "Animal"));
                animal.setPropertyValue("nombre", "Prueba");
                animal.setPropertyValue("sexo", "HEMBRA");
                animal.setPropertyValue("anioNacimiento", 2020);
                animal.setPropertyValue("fechaIngreso", LocalDate.of(2026, 1, 1));
                animal.setPropertyValue("especie", entityManager
                        .createQuery("select e from Especie e where e.nombre = 'Perro'").getSingleResult());
                animal.setPropertyValue("ficha", ficha.getWrappedInstance());

                entityManager.persist(animal.getWrappedInstance());
                entityManager.flush();
                Object conFicha = entityManager.createQuery("select count(f) from FichaVeterinaria f").getSingleResult();

                animal.setPropertyValue("ficha", null);
                entityManager.flush();
                Object sinFicha = entityManager.createQuery("select count(f) from FichaVeterinaria f").getSingleResult();
                return conFicha + "," + sinFicha;
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("No existe la clase " + e.getMessage());
            } finally {
                estado.setRollbackOnly();
            }
        });
    }

    /** Lee la propiedad edad de Luna con reflexión (la clase puede no tenerla todavía). */
    private Object leerEdadDeLuna() {
        Object luna = entityManager.createQuery("select a from Animal a where a.nombre = 'Luna'").getSingleResult();
        return new BeanWrapperImpl(luna).getPropertyValue("edad");
    }

    /** Indica si JPA considera persistente el atributo edad de Animal. */
    private Object edadEsPersistente() {
        for (EntityType<?> entidad : entityManager.getMetamodel().getEntities()) {
            if (entidad.getName().equals("Animal")) {
                for (Attribute<?, ?> atributo : entidad.getAttributes()) {
                    if (atributo.getName().equals("edad")) {
                        return true;
                    }
                }
                return false;
            }
        }
        throw new IllegalStateException("Animal no es una entidad");
    }

    /** El mensaje de la causa más interna, recortado. */
    private String resumen(Throwable e) {
        Throwable causa = e;
        while (causa.getCause() != null && causa.getCause() != causa) {
            causa = causa.getCause();
        }
        String mensaje = String.valueOf(causa.getMessage());
        return mensaje.length() > 160 ? mensaje.substring(0, 160) + "…" : mensaje;
    }
}
