package com.dwes.protectora.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "animal")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String nombre;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    @Column(nullable = false)
    private Integer anioNacimiento;

    @Column(nullable = false)
    private LocalDate fechaIngreso;

    @ManyToOne
    @JoinColumn(name = "especie_id", nullable = false)
    private Especie especie;

    @OneToOne
    @JoinColumn(name = "ficha_id", unique = true)
    private FichaVeterinaria ficha;

    @ManyToOne
    @JoinColumn(name = "adoptado_por")
    private Adoptante adoptante;

    @ManyToMany
    @JoinTable(name = "animal_voluntario",
            joinColumns = @JoinColumn(name = "animal_id"),
            inverseJoinColumns = @JoinColumn(name = "voluntario_id"))
    private List<Voluntario> voluntarios;

    @Transient
    private int edad;

    public Animal() {}
    public Animal(Long id, Sexo sexo, String nombre, Integer anio_nacimiento, LocalDate fecha_ingreso, Especie especie, FichaVeterinaria fichaVeterinaria, Adoptante adoptante) {
        this.id = id;
        this.sexo = sexo;
        this.nombre = nombre;
        this.anioNacimiento = anio_nacimiento;
        this.fechaIngreso = fecha_ingreso;
        this.especie = especie;
        this.ficha = fichaVeterinaria;
        this.adoptante = adoptante;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public Integer getAnioNacimiento() {
        return anioNacimiento;
    }

    public void setAnioNacimiento(Integer anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public FichaVeterinaria getFicha() {
        return ficha;
    }

    public void setFicha(FichaVeterinaria ficha) {
        this.ficha = ficha;
    }

    public Adoptante getAdoptante() {
        return adoptante;
    }

    public void setAdoptante(Adoptante adoptante) {
        this.adoptante = adoptante;
    }

    public int getEdad() {
        return LocalDate.now().getYear() - getAnioNacimiento();
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
