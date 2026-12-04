package com.dwes.protectora.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "ficha")
public class FichaVeterinaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private boolean vacunado;

    @Column(nullable = false)
    private boolean esterilizado;

    private LocalDate ultima_revision;

    @OneToOne(mappedBy = "ficha")
    private Animal animal;

    public FichaVeterinaria() {}
    public FichaVeterinaria(Long id, boolean vacunado, boolean esterilizado, LocalDate ultima_revision) {
        this.id = id;
        this.vacunado = vacunado;
        this.esterilizado = esterilizado;
        this.ultima_revision = ultima_revision;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isVacunado() {
        return vacunado;
    }

    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }

    public boolean isEsterilizado() {
        return esterilizado;
    }

    public void setEsterilizado(boolean esterilizado) {
        this.esterilizado = esterilizado;
    }

    public LocalDate getUltima_revision() {
        return ultima_revision;
    }

    public void setUltima_revision(LocalDate ultima_revision) {
        this.ultima_revision = ultima_revision;
    }
}
