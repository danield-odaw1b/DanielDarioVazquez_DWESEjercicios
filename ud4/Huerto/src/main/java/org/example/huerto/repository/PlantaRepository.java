package org.example.huerto.repository;

import org.example.huerto.model.Planta;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
import java.util.List;

@Repository
public class PlantaRepository {
    private List<Planta> lista = new ArrayList<>();
    private Long ultimoId = 0L;

    public List<Planta> findAll() {
        return lista;
    }

    public Planta findById(Long id){
        return lista.stream()
                .filter( planta -> planta.getId().equals(id))
                .findFirst().orElse(null);
    }

    public Planta findByName(String name){
        return lista.stream()
                .filter(planta -> planta.getNombre().equals(name))
                .findFirst().orElse(null);
    }

    public Planta save(Planta nueva){
        if (nueva.getId() == null){
            nueva.setId(++ultimoId);
            lista.add(nueva);
            return nueva;
        }
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getId().equals(nueva.getId())){
                lista.set(i, nueva);
                return nueva;
            }
        }
        lista.add(nueva);
        return nueva;
    }

    public Planta cosechar(Long id){
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getId() == id){
                lista.get(i).setEjemplares(lista.get(i).getEjemplares()-1);
                return lista.get(i);
            }
        }
        return null;
    }

    public Planta delete(Planta plantaBorrable){
        for (Planta p : lista){
            if (plantaBorrable.getId() == p.getId()){
                lista.remove(plantaBorrable);
                return plantaBorrable;
            }
        }
        return null;
    }

}
