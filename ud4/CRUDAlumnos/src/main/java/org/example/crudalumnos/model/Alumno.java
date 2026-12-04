package org.example.crudalumnos.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Alumno {

    private Long id;
    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;
    @Min(value = 1, message = "La edad no puede ser inferior a 1")
    @Max(value = 99, message = "La edad no puede ser superior a 99")
    private int edad;
    private String nombreUsuario;
    private boolean activo;

    public Alumno() {}
    public Alumno(Long id, String nombre,int edad, String nombreUsuario,  boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.nombreUsuario = nombreUsuario;
        this.edad = edad;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
