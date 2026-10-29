package com.dwes.protectora.comprobacion;

import java.util.function.Supplier;

/**
 * Una comprobación: una consulta JPQL y el resultado que debe dar, o una prueba
 * programada que devuelve un texto. No hace falta tocarla.
 */
public class Comprobacion {

    private final String grupo;
    private final String descripcion;
    private final String consulta;
    private final String esperado;
    private final Supplier<Object> prueba;
    private String obtenido;
    private String error;

    public Comprobacion(String grupo, String descripcion, String consulta, String esperado) {
        this(grupo, descripcion, consulta, esperado, null);
    }

    public Comprobacion(String grupo, String descripcion, String consulta, String esperado, Supplier<Object> prueba) {
        this.grupo = grupo;
        this.descripcion = descripcion;
        this.consulta = consulta;
        this.esperado = esperado;
        this.prueba = prueba;
    }

    public boolean isCorrecta() {
        return esperado.equals(obtenido);
    }

    public String getGrupo() {
        return grupo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getConsulta() {
        return consulta;
    }

    public String getEsperado() {
        return esperado;
    }

    public Supplier<Object> getPrueba() {
        return prueba;
    }

    public String getObtenido() {
        return obtenido;
    }

    public void setObtenido(String obtenido) {
        this.obtenido = obtenido;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
