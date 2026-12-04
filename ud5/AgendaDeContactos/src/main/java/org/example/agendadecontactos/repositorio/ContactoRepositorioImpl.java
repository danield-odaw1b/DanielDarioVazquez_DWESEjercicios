package org.example.agendadecontactos.repositorio;

import org.example.agendadecontactos.modelo.Contacto;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@ConditionalOnProperty(name = "app.repositorio", havingValue = "memoria")
public class ContactoRepositorioImpl implements ContactoRepositorio {
    private List<Contacto> lista = new ArrayList<>();
    private Long ultimoId = 1L;

    @Override
    public List<Contacto> findAll(){ return this.lista; }

    @Override
    public Contacto save (Contacto contacto){
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getId() == contacto.getId()){
                lista.set(i, contacto);
                return contacto;
            }
        }
        contacto.setId(++ultimoId);
        lista.add(contacto);
        return contacto;
    }
}
