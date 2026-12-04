package org.example.practicaservidorud1.service;

import org.example.practicaservidorud1.dto.AnimalDTO;
import org.example.practicaservidorud1.exception.ValidarDatosException;
import org.example.practicaservidorud1.mapper.AnimalMapper;
import org.example.practicaservidorud1.model.Animal;
import org.example.practicaservidorud1.repository.AnimalRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    AnimalRepositoryImpl animalRepository;

    public AnimalService(AnimalRepositoryImpl animalRepository) {
        this.animalRepository = animalRepository;
    }

    //Obtener todos los animales
    public List<Animal> obtenerAnimales() {
        return animalRepository.findAll();
    }
    //Mandar un animal nuevo a la lista de animales
    public AnimalDTO crear(AnimalDTO nuevoAnimalDTO) {
        Animal nuevoAnimal = AnimalMapper.toAnimal(nuevoAnimalDTO);
        if (validarNombreAnimal(nuevoAnimal)){
          Animal animalGuardado = animalRepository.save(nuevoAnimal);
          return AnimalMapper.toAnimalDTO(nuevoAnimal);
        } else {
            return null;
        }
    }
    // Comprobar que no se repita el nombre
    private boolean validarNombreAnimal(Animal animal) {
        if (animalRepository.findByName(animal.getNombre()) == null){
            //No existe ningún animal con ese nombre
            return true;
        } else {
            //Sí existe un animal con ese nombre = return false
            throw new ValidarDatosException("Nombre repetido");

        }
    }


}
