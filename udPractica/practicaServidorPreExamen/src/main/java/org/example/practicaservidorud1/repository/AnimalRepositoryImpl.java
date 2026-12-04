package org.example.practicaservidorud1.repository;

import org.example.practicaservidorud1.model.Animal;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AnimalRepositoryImpl implements AnimalRepository {
    private List<Animal> animaList = new ArrayList<>();
    private Long ultimoId = 0L;

    //Buscar todos los animales
    @Override
    public List<Animal> findAll(){
        return animaList;
    }

    //Buscar por ID
    @Override
    public Animal findById(Long id) {
        return animaList.stream()
                .filter(animal -> animal.getId().equals(id))
                        .findFirst().orElse(null);
    }

    //Buscar por nombre
    @Override
    public Animal findByName(String name){
        return animaList.stream()
                .filter(animal -> animal.getNombre().equals(name))
                .findFirst().orElse(null);
    }

    //Guardar un nuevo animal
    @Override
    public Animal save(Animal nuevo){
        // El animal nuevo no tiene ID
        if (nuevo.getId() == null){
            nuevo.setId(++ultimoId);
            animaList.add(nuevo);
            return nuevo;
        }
        //Tiene ID, lo buscamos en la lista para sustituir
        for (int i = 0; i < animaList.size(); i++){
            if (animaList.get(i).getId().equals(nuevo.getId())){
                animaList.set(i, nuevo);
                return nuevo;
            }
        }
        //Caso poco probable, que tenga ID pero que no esté en la lista
        animaList.add(nuevo);
        return nuevo;
    }

}
