package com.dwes.protectora.preguntas;

import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.BeanWrapperImpl;

/**
 * Una pregunta de la página /preguntas con el resultado esperado y el que da tu consulta.
 * No hace falta tocar esta clase.
 */
public class Pregunta {

    private static final int MAXIMO_NOMBRES = 9;

    private final String id;
    private final String enunciado;
    private final String esperado;
    private final boolean decimal;
    private final Object resultado;

    private Pregunta(String id, String enunciado, String esperado, boolean decimal, Object resultado) {
        this.id = id;
        this.enunciado = enunciado;
        this.esperado = esperado;
        this.decimal = decimal;
        this.resultado = resultado;
    }

    public static Pregunta lista(String id, String enunciado, int cuantos, String primero, Object resultado) {
        return new Pregunta(id, enunciado, cuantos + " · " + primero, false, resultado);
    }

    public static Pregunta numero(String id, String enunciado, long esperado, Object resultado) {
        return new Pregunta(id, enunciado, String.valueOf(esperado), false, resultado);
    }

    public static Pregunta decimal(String id, String enunciado, double esperado, Object resultado) {
        return new Pregunta(id, enunciado, formato(esperado), true, resultado);
    }

    public static Pregunta siNo(String id, String enunciado, boolean esperado, Object resultado) {
        return new Pregunta(id, enunciado, esperado ? "Sí" : "No", false, resultado);
    }

    public String getId() {
        return id;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getEsperado() {
        return esperado;
    }

    public boolean isRespondida() {
        return resultado != null;
    }

    public String getObtenido() {
        Object resultado = this.resultado;
        if (resultado instanceof Optional<?> opcional) {
            resultado = opcional.isPresent() ? opcional.get() : "sin valor";
        }
        if (decimal && resultado instanceof Number numero) {
            return formato(numero.doubleValue());
        }
        if (resultado instanceof Collection<?> lista) {
            return lista.isEmpty() ? "0" : lista.size() + " · " + nombre(lista.iterator().next());
        }
        if (resultado instanceof Boolean valor) {
            return valor ? "Sí" : "No";
        }
        return String.valueOf(resultado);
    }

    public boolean isCorrecta() {
        return isRespondida() && esperado.equals(getObtenido());
    }

    public String getNombres() {
        if (resultado instanceof Collection<?> lista && !lista.isEmpty()) {
            String nombres = lista.stream().limit(MAXIMO_NOMBRES).map(Pregunta::nombre).collect(Collectors.joining(", "));
            return lista.size() > MAXIMO_NOMBRES ? nombres + ", …" : nombres;
        }
        return null;
    }

    private static String formato(double valor) {
        return String.format(Locale.forLanguageTag("es-ES"), "%.2f", valor);
    }

    private static String nombre(Object elemento) {
        return String.valueOf(new BeanWrapperImpl(elemento).getPropertyValue("nombre"));
    }
}
