package org.example.practicaservidorud1.repository;

import org.example.practicaservidorud1.model.Animal;

import java.util.List;

public interface AnimalRepository {
    public List<Animal> findAll();
    public Animal save(Animal nuevo);
    public Animal findById(Long id);
    public Animal findByName(String nombre);
}