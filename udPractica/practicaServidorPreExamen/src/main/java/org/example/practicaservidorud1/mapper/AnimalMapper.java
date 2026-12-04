package org.example.practicaservidorud1.mapper;

import org.example.practicaservidorud1.dto.AnimalDTO;
import org.example.practicaservidorud1.model.Animal;

public class AnimalMapper {
    public static AnimalDTO toAnimalDTO(Animal animal){
        return new AnimalDTO(animal.getId(), animal.getNombre());
    }
    public static Animal toAnimal(AnimalDTO animalDTO) {
        return new Animal(animalDTO.getId(), animalDTO.getNombre());
    }
}
