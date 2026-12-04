package org.example.huerto.service;

import org.example.huerto.errors.ValidationException;
import org.example.huerto.model.Planta;
import org.example.huerto.repository.PlantaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlantaService {
    PlantaRepository plantaRepository;

    public PlantaService(PlantaRepository plantaRepository) { this.plantaRepository = plantaRepository;}

    public List<Planta> obtenerPlantas() { return  plantaRepository.findAll();}

    public Planta crear(Planta planta) {
        if (validarNombre(planta)){
            return plantaRepository.save(planta);
        }
        return null;
    }

    public Planta cosecharPlanta(Long id){
       return plantaRepository.cosechar(id);
    }

    public boolean validarNombre(Planta planta){
        if (plantaRepository.findByName(planta.getNombre()) != null){
           //ya existe una planta con ese nombre
            throw new ValidationException("Nombre repetido");
        }
        //No existe ninguna planta con ese nombre
        return true;
    }
}
